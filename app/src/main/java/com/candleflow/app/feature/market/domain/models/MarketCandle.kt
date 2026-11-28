package com.candleflow.app.feature.market.domain.models

import java.math.BigDecimal

data class MarketCandle(
    val openTime: Long,
    val closeTime: Long,
    val open: BigDecimal,
    val high: BigDecimal,
    val low: BigDecimal,
    val close: BigDecimal
)