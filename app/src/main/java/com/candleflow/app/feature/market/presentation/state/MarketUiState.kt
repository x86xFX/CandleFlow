package com.candleflow.app.feature.market.presentation.state

import androidx.compose.runtime.Stable
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.domain.models.Wallet
import com.candleflow.app.feature.market.presentation.models.MarketLivePriceUiModel
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf
import java.math.BigDecimal

@Stable
data class MarketUiState(
    val liveData: MarketLivePriceUiModel? = null,
    val candles: PersistentList<MarketCandle> = persistentListOf(),
    val isCandleLoading: Boolean = true,
    val hasCandleError: Boolean = false,
    val currentFilter: HistoryTime = HistoryTime.ONE_HOUR,
    val isTransactionSheetOpen: Boolean = false,
    val currentTransactionType: TransactionType = TransactionType.BUY,
    val wallet: Wallet? = null,
    val balancePreview: BalanceData? = null,
    val isTransactionSubmitting: Boolean = false,
    val transactionError: String? = null
) {
    data class BalanceData(
        val currencyAmount: BigDecimal,
        val cryptoAmount: BigDecimal,
        val receiveAmount: BigDecimal
    )
}