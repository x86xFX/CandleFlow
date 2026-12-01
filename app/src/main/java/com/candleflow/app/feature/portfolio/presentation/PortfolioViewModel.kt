package com.candleflow.app.feature.portfolio.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candleflow.app.core.domain.models.ConnectionStatus
import com.candleflow.app.core.domain.models.Wallet
import com.candleflow.app.core.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.core.domain.usecases.GetWalletUseCase
import com.candleflow.app.feature.portfolio.presentation.state.PortfolioUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    getWalletUseCase: GetWalletUseCase,
    liveTradePriceUseCase: GetLiveTradePriceUseCase
) : ViewModel() {

    private val walletStream = getWalletUseCase()
        .map<Wallet, Wallet?> { it }
        .onStart { emit(null) }

    val uiState = combine(
        walletStream,
        liveTradePriceUseCase()
    ) { wallet, feed ->

        val price = feed.recentData?.price

        val valuation = when {
            wallet == null -> null
            wallet.btcBalance.signum() == 0 -> wallet.usdBalance
            price != null -> wallet.usdBalance + wallet.btcBalance.multiply(price)
            else -> null
        }

        PortfolioUiState(
            wallet = wallet,
            liveBTCValue = price,
            connectionState = feed.connectionStatus,
            totalValuation = valuation
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PortfolioUiState(connectionState = ConnectionStatus.RECONNECTING)
    )
}