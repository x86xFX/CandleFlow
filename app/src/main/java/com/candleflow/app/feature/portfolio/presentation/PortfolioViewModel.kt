package com.candleflow.app.feature.portfolio.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candleflow.app.core.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.core.domain.usecases.GetWalletUseCase
import com.candleflow.app.core.domain.models.ConnectionStatus
import com.candleflow.app.feature.market.domain.models.MarketTicker
import com.candleflow.app.feature.market.domain.models.Wallet
import com.candleflow.app.feature.portfolio.presentation.state.PortfolioUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.flow.stateIn
import java.math.BigDecimal
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    getWalletUseCase: GetWalletUseCase,
    liveTradePriceUseCase: GetLiveTradePriceUseCase
) : ViewModel() {

    private sealed interface PriceState {
        data class Live(val price: BigDecimal) : PriceState
        data object Reconnecting : PriceState
        data object Offline : PriceState
    }

    private val walletStream = getWalletUseCase()
        .map<Wallet, Wallet?> { it }
        .onStart { emit(null) }

    private val priceStream = liveTradePriceUseCase()
        .map<MarketTicker, PriceState> { PriceState.Live(it.price) }
        .retryWhen { cause, attempt ->
            if (cause is CancellationException) throw cause

            emit(PriceState.Offline)
            delay((if (attempt < 3) 1_500L else 10_000L).milliseconds)
            emit(PriceState.Reconnecting)
            true
        }
        .onStart { emit(PriceState.Reconnecting) }

    val uiState = combine(walletStream, priceStream) { currentWallet, currentPrice ->

        val livePrice = (currentPrice as? PriceState.Live)?.price

        PortfolioUiState(
            wallet = currentWallet,
            liveBTCValue = livePrice,
            connectionState = when (currentPrice) {
                is PriceState.Live -> ConnectionStatus.LIVE
                PriceState.Reconnecting -> ConnectionStatus.RECONNECTING
                PriceState.Offline -> ConnectionStatus.OFFLINE
            },
            totalValuation = if (currentWallet != null && livePrice != null) {
                currentWallet.usdBalance + currentWallet.btcBalance.multiply(livePrice)
            } else null
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(
            stopTimeoutMillis = 5_000,
            replayExpirationMillis = 0
        ),
        initialValue = PortfolioUiState(connectionState = ConnectionStatus.RECONNECTING)
    )
}
