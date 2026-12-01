package com.candleflow.app.core.domain.models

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