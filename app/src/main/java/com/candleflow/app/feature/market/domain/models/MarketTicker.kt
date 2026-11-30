package com.candleflow.app.feature.market.domain.models

import java.math.BigDecimal

data class MarketTicker(
    val price: BigDecimal,
    val changePercent24h: BigDecimal,
    val eventTimeMillis: Long
)