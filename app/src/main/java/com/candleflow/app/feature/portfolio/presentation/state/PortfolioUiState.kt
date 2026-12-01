package com.candleflow.app.feature.portfolio.presentation.state

import com.candleflow.app.core.domain.models.ConnectionStatus
import com.candleflow.app.feature.market.domain.models.Wallet
import java.math.BigDecimal

data class PortfolioUiState(
    val liveBTCValue: BigDecimal? = null,
    val wallet: Wallet? = null,
    val connectionState: ConnectionStatus = ConnectionStatus.LIVE,
    val totalValuation: BigDecimal? = null
)