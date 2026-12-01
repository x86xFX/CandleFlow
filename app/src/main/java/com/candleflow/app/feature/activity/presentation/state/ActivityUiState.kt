package com.candleflow.app.feature.activity.presentation.state

import com.candleflow.app.feature.market.domain.models.Trade
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

data class ActivityUiState(
    val trades: PersistentList<Trade> = persistentListOf()
)