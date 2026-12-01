package com.candleflow.app.core.domain.models

import java.math.BigDecimal

data class Wallet(
    val id: Long = 0,
    val usdBalance: BigDecimal,
    val btcBalance: BigDecimal
)