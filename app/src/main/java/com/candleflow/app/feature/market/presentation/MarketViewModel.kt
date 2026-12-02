package com.candleflow.app.feature.market.presentation

import android.icu.text.NumberFormat
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candleflow.app.core.domain.models.ConnectionStatus
import com.candleflow.app.core.domain.models.TransactionType
import com.candleflow.app.core.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.core.domain.usecases.GetWalletUseCase
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.calculateTrade
import com.candleflow.app.feature.market.domain.usecases.CompleteTransactionUseCase
import com.candleflow.app.feature.market.domain.usecases.GetCandlesUseCase
import com.candleflow.app.feature.market.presentation.events.MarketUiEvents
import com.candleflow.app.feature.market.presentation.models.MarketLivePriceUiModel
import com.candleflow.app.feature.market.presentation.models.PriceTrend
import com.candleflow.app.feature.market.presentation.state.MarketUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.math.RoundingMode
import java.util.Locale
import javax.inject.Inject
import kotlin.time.Clock

@HiltViewModel
class MarketViewModel @Inject constructor(
    private val getCandlesUseCase: GetCandlesUseCase,
    private val getLiveTradePriceUseCase: GetLiveTradePriceUseCase,
    private val completeTransactionUseCase: CompleteTransactionUseCase,
    private val getWalletUseCase: GetWalletUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private companion object {
        const val FILTER_KEY = "market_history_interval"
    }

    private val initialFilter = HistoryTime.entries.firstOrNull {
        it.duration == savedStateHandle.get<String>(FILTER_KEY)
    } ?: HistoryTime.ONE_HOUR

    private val _uiState = MutableStateFlow(MarketUiState(currentFilter = initialFilter))
    val uiState = _uiState.asStateFlow()

    var amount by mutableStateOf(TextFieldState())

    private var initialCandleJob: Job? = null
    private var livePriceJob: Job? = null
    private var latestPrice: BigDecimal? = null

    init {
        loadWallet()
        loadCandles(initialFilter)
        subscribeLivePriceChanges()
        onRunPredictions()
    }

    fun onEvent(events: MarketUiEvents) {
        when (events) {
            is MarketUiEvents.OnChartFilterChange -> onFilterChange(filter = events.time)
            MarketUiEvents.OnDismissTransactionSheet -> onDismissTransactionSheet()
            is MarketUiEvents.OnOpenTransactionSheet -> onTransactionSheetChange(events.type)
            MarketUiEvents.OnTransaction -> onTransaction()
            MarketUiEvents.OnChartNetworkAvailable -> onChartNetworkAvailable()
        }
    }

    private fun onTransaction() {
        val state = uiState.value
        if (state.isTransactionSubmitting) return

        val enteredAmount = amount.text.toString().toBigDecimalOrNull()
        val executionPrice = latestPrice
        if (
            enteredAmount == null ||
            executionPrice == null ||
            state.liveData?.connectionStatus != ConnectionStatus.LIVE
        ) {
            _uiState.update { it.copy(transactionError = "Enter an amount while the price is live") }
            return
        }

        val type = state.currentTransactionType
        val transactionAt = Clock.System.now().toEpochMilliseconds()

        _uiState.update { it.copy(isTransactionSubmitting = true, transactionError = null) }

        viewModelScope.launch {
            try {
                completeTransactionUseCase(
                    enteredAmount = enteredAmount,
                    type = type,
                    executionPrice = executionPrice,
                    executedAtMillis = transactionAt
                )

                amount.edit { replace(0, length, "") }

                _uiState.update {
                    it.copy(isTransactionSheetOpen = false, isTransactionSubmitting = false)
                }

            } catch (cancelled: CancellationException) {
                throw cancelled

            } catch (error: Exception) {
                _uiState.update {
                    it.copy(
                        isTransactionSubmitting = false,
                        transactionError = error.message ?: "Trade could not be completed"
                    )
                }
            }
        }
    }

    private fun onFilterChange(filter: HistoryTime) {
        if (filter == _uiState.value.currentFilter) return
        savedStateHandle[FILTER_KEY] = filter.duration
        _uiState.update {
            it.copy(
                currentFilter = filter,
                candles = persistentListOf(),
                isCandleLoading = true,
                hasCandleError = false
            )
        }
        loadCandles(filter)
    }

    private fun onTransactionSheetChange(type: TransactionType) {
        _uiState.update {
            it.copy(
                isTransactionSheetOpen = true,
                currentTransactionType = type,
                transactionError = null
            )
        }
        updatePredictions(amount.text.toString())
    }

    private fun onDismissTransactionSheet() {
        if (uiState.value.isTransactionSubmitting) return
        amount.clearText()
        _uiState.update {
            it.copy(
                isTransactionSheetOpen = false,
                currentTransactionType = TransactionType.BUY,
                transactionError = null
            )
        }
    }

    private fun onChartNetworkAvailable() {
        val state = _uiState.value
        if (initialCandleJob?.isActive == true) return

        if (state.hasCandleError || state.candles.isEmpty()) {
            loadCandles(state.currentFilter)
        }
    }

    private fun loadCandles(filter: HistoryTime) {
        initialCandleJob?.cancel()
        initialCandleJob = viewModelScope.launch {
            _uiState.update { it.copy(isCandleLoading = true, hasCandleError = false) }
            getCandlesUseCase(filter).fold(
                onSuccess = { candles ->
                    _uiState.update {
                        it.copy(
                            candles = candles.toPersistentList(),
                            isCandleLoading = false
                        )
                    }
                },
                onFailure = {
                    _uiState.update { state ->
                        state.copy(isCandleLoading = false, hasCandleError = true)
                    }
                }
            )
        }
    }

    private fun subscribeLivePriceChanges() {
        livePriceJob?.cancel()

        livePriceJob = getLiveTradePriceUseCase()
            .onEach { feed ->
                val trade = feed.recentData
                latestPrice = if (feed.connectionStatus == ConnectionStatus.LIVE) {
                    trade?.price
                } else null

                val liveData = trade?.let {
                    val formattedPrice = NumberFormat.getNumberInstance(Locale.US)
                        .apply {
                            minimumFractionDigits = 2
                            maximumFractionDigits = 2
                        }
                        .format(it.price)

                    MarketLivePriceUiModel(
                        priceText = formattedPrice,
                        changeText = it.changePercent24h.abs()
                            .setScale(2, RoundingMode.HALF_UP)
                            .toPlainString(),
                        trend = when (it.changePercent24h.signum()) {
                            1 -> PriceTrend.UP
                            -1 -> PriceTrend.DOWN
                            else -> PriceTrend.FLAT
                        },
                        connectionStatus = feed.connectionStatus
                    )
                }

                _uiState.update { it.copy(liveData = liveData) }

                updatePredictions(amount.text.toString())
            }
            .launchIn(viewModelScope)
    }

    private fun loadWallet() {
        getWalletUseCase()
            .onEach { wallet ->
                _uiState.update { it.copy(wallet = wallet) }
                updatePredictions(amount.text.toString())
            }
            .launchIn(viewModelScope)
    }

    private fun onRunPredictions() {
        snapshotFlow { amount.text.toString() }
            .onEach { updatePredictions(enteredAmount = it) }
            .launchIn(viewModelScope)
    }

    private fun updatePredictions(enteredAmount: String) {
        val state = uiState.value
        val wallet = state.wallet
        val liveData = state.liveData
        val livePrice = latestPrice
        val entered = enteredAmount.toBigDecimalOrNull()

        val result = if (
            wallet != null &&
            livePrice != null &&
            entered != null &&
            liveData?.connectionStatus == ConnectionStatus.LIVE
        ) {
            runCatching {
                val (walletAfter, trade) = wallet.calculateTrade(
                    state.currentTransactionType, entered, livePrice, 0L
                )
                MarketUiState.BalanceData(
                    currencyAmount = walletAfter.usdBalance,
                    cryptoAmount = walletAfter.btcBalance,
                    receiveAmount = when (trade.type) {
                        TransactionType.BUY -> trade.btcQuantity
                        TransactionType.SELL -> trade.usdAmount
                    }
                )
            }.getOrNull()
        } else null

        _uiState.update {
            it.copy(balancePreview = result)
        }
    }
}