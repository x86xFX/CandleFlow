package com.candleflow.app.core.presentation.util

import com.candleflow.app.core.domain.models.ConnectionStatus

val ConnectionStatus.label: String
    get() = when (this) {
        ConnectionStatus.LIVE -> "Live"
        ConnectionStatus.RECONNECTING -> "Reconnecting"
        ConnectionStatus.OFFLINE -> "Offline"
    }

val ConnectionStatus?.alertLabel: String
    get() = when (this) {
        ConnectionStatus.RECONNECTING -> "Reconnecting..."
        ConnectionStatus.OFFLINE -> "Offline"
        else -> ""
    }

val ConnectionStatus?.alertDescription: String
    get() = when (this) {
        ConnectionStatus.RECONNECTING -> "Balances available · Trading paused"
        ConnectionStatus.OFFLINE -> "Last saved market view · Trading paused"
        else -> ""
    }