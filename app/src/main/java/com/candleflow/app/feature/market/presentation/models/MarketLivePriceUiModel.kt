package com.candleflow.app.feature.market.presentation.models

import com.candleflow.app.core.domain.models.ConnectionStatus

enum class PriceTrend {
    UP, DOWN, FLAT
}

data class MarketLivePriceUiModel(
    val priceText: String,
    val changeText: String,
    val trend: PriceTrend,
    val connectionStatus: ConnectionStatus
)