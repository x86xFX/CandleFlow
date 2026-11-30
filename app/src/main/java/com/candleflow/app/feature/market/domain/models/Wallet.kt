package com.candleflow.app.feature.market.domain.models

import java.math.BigDecimal

data class Wallet(
    val id: Long = 0,
    val usdBalance: BigDecimal,
    val btcBalance: BigDecimal
)