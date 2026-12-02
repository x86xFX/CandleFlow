package com.candleflow.app.core.domain.models

data class TradeFeedState(
    val recentData: MarketTicker? = null,
    val connectionStatus: ConnectionStatus = ConnectionStatus.RECONNECTING
)