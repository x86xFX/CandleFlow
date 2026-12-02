package com.candleflow.app.core.domain.models

import java.math.BigDecimal

data class MarketTicker(
    val price: BigDecimal,
    val changePercent24h: BigDecimal,
    val eventTimeMillis: Long
)