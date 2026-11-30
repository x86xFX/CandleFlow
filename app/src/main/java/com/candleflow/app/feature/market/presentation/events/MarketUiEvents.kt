package com.candleflow.app.feature.market.presentation.events

import androidx.compose.runtime.Immutable
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.TransactionType

@Immutable
sealed interface MarketUiEvents {
    data class OnChartFilterChange(val time: HistoryTime) : MarketUiEvents
    data object OnSubscribeLivePriceChange : MarketUiEvents
    data class OnOpenTransactionSheet(val type: TransactionType) : MarketUiEvents
    data object OnDismissTransactionSheet : MarketUiEvents
    data object OnTransaction : MarketUiEvents
}