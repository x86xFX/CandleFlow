package com.candleflow.app.feature.market.presentation

import android.icu.text.NumberFormat
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.usecases.GetCandlesUseCase
import com.candleflow.app.feature.market.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.feature.market.presentation.events.MarketUiEvents
import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus
import com.candleflow.app.feature.market.presentation.models.MarketLivePriceUiModel
import com.candleflow.app.feature.market.presentation.models.PriceTrend
import com.candleflow.app.feature.market.presentation.state.MarketUiState
import com.candleflow.app.feature.market.presentation.state.TransactionType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.math.RoundingMode
import java.util.Locale
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class MarketViewModel @Inject constructor(
    private val getCandlesUseCase: GetCandlesUseCase,
    private val getLiveTradePriceUseCase: GetLiveTradePriceUseCase,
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

    init {
        loadCandles(initialFilter)
        subscribeLivePriceChanges()
    }

    fun onEvent(events: MarketUiEvents) {
        when (events) {
            is MarketUiEvents.OnChartFilterChange -> onFilterChange(filter = events.time)
            MarketUiEvents.OnSubscribeLivePriceChange -> subscribeLivePriceChanges()
            is MarketUiEvents.OnOpenTransactionSheet -> onTransactionSheetChange(events.type)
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
                currentTransactionType = type
            )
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
            .retryWhen { cause, attempt ->
                if (cause is CancellationException) return@retryWhen false

                _uiState.update {
                    it.copy(
                        livePrice = it.livePrice?.copy(
                            connectionStatus = MarketConnectionStatus.RECONNECTING
                        )
                    )
                }

                val retryDelay = if (attempt <= 3) 1_500L else 10_000L
                delay(retryDelay.milliseconds)
                true
            }
            .onEach { trade ->
                val formattedPrice = NumberFormat.getNumberInstance(Locale.US)
                    .apply {
                        minimumFractionDigits = 2
                        maximumFractionDigits = 2
                    }
                    .format(trade.price)

                val trend = when(trade.changePercent24h.signum()) {
                    1 -> PriceTrend.UP
                    -1 -> PriceTrend.DOWN
                    else -> PriceTrend.FLAT
                }

                val changeText = trade.changePercent24h.abs()
                    .setScale(2, RoundingMode.HALF_UP)
                    .toPlainString()

                _uiState.update { state ->
                    state.copy(
                        livePrice = MarketLivePriceUiModel(
                            priceText = formattedPrice,
                            changeText = changeText,
                            trend = trend,
                            connectionStatus = MarketConnectionStatus.LIVE
                        )
                    )
                }
            }
            .launchIn(viewModelScope)
    }
}
