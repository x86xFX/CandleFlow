package com.candleflow.app.feature.market.presentation.events

import androidx.compose.runtime.Immutable
import com.candleflow.app.feature.market.domain.models.HistoryTime

@Immutable
sealed interface MarketUiEvents {
    data class OnChartFilterChange(val time: HistoryTime) : MarketUiEvents
    data object OnSubscribeLivePriceChange : MarketUiEvents
}