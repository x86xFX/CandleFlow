package com.candleflow.app.feature.market.data.remote.mapper

import com.candleflow.app.feature.market.data.remote.dto.BinanceKlineDto
import com.candleflow.app.feature.market.domain.models.MarketCandle
import java.math.BigDecimal

fun BinanceKlineDto.toMarketCandle(): MarketCandle {
    return MarketCandle(
        openTime = openTime,
        closeTime = closeTime,
        open = BigDecimal(open),
        high = BigDecimal(high),
        low = BigDecimal(low),
        close = BigDecimal(close)
    )
}