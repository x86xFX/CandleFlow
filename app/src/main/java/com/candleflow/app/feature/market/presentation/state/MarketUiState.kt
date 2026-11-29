package com.candleflow.app.feature.market.presentation.state

import androidx.compose.runtime.Stable
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.presentation.models.MarketLivePriceUiModel
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf

@Stable
data class MarketUiState(
    val livePrice: MarketLivePriceUiModel? = null,
    val candles: PersistentList<MarketCandle> = persistentListOf(),
    val isCandleLoading: Boolean = true,
    val hasCandleError: Boolean = false,
    val currentFilter: HistoryTime = HistoryTime.ONE_HOUR,
    val isTransactionSheetOpen: Boolean = false,
    val currentTransactionType: TransactionType = TransactionType.BUY,
    val walletAmount: Double = 0.0,
    val receiveAmount: Double = 0.0,
    val balancePreview: BalanceData? = null
) {
    data class BalanceData(
        val currencyAmount: Double,
        val cryptoAmount: Double
    )
}
