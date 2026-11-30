package com.candleflow.app.feature.market.presentation.models

enum class MarketConnectionStatus {
    LIVE,
    RECONNECTING,
    OFFLINE
}

enum class PriceTrend {
    UP, DOWN, FLAT
}

data class MarketLivePriceUiModel(
    val priceText: String,
    val changeText: String,
    val trend: PriceTrend,
    val connectionStatus: MarketConnectionStatus
)