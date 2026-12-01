package com.candleflow.app.feature.market.domain.models

import com.candleflow.app.core.domain.models.TransactionType
import java.math.BigDecimal

data class Trade(
    val id: Long = 0,
    val type: TransactionType,
    val btcQuantity: BigDecimal,
    val usdAmount: BigDecimal,
    val purchasedTimeLiveUSDPrice: BigDecimal,
    val purchasedAtMillis: Long,
    val usdBalanceAfterPurchase: BigDecimal,
    val btcBalanceAfterPurchase: BigDecimal
)