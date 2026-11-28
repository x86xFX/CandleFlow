package com.candleflow.app.feature.market.presentation.state

import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.presentation.models.MarketPreviewUiModel
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

data class MarketUiState(
    val preview: MarketPreviewUiModel? = null,
    val candles: PersistentList<MarketCandle> = persistentListOf(),
    val currentFilter: HistoryTime = HistoryTime.ONE_HOUR,
    val isLoading: Boolean = false,
    val hasChartError: Boolean = false
)