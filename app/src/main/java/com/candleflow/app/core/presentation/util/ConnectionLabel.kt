package com.candleflow.app.core.presentation.util

import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus

val MarketConnectionStatus.label: String
    get() = when (this) {
        MarketConnectionStatus.LIVE -> "Live"
        MarketConnectionStatus.RECONNECTING -> "Reconnecting"
        MarketConnectionStatus.OFFLINE -> "Offline"
    }

val MarketConnectionStatus?.alertLabel: String
    get() = when (this) {
        MarketConnectionStatus.RECONNECTING -> "Reconnecting..."
        MarketConnectionStatus.OFFLINE -> "Offline"
        else -> ""
    }

val MarketConnectionStatus?.alertDescription: String
    get() = when (this) {
        MarketConnectionStatus.RECONNECTING -> "Balances available · Trading paused"
        MarketConnectionStatus.OFFLINE -> "Last saved market view · Trading paused"
        else -> ""
    }