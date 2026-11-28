package com.candleflow.app.feature.market.data.remote.dto

data class BinanceKlineDto(
    val openTime: Long,
    val open: String,
    val high: String,
    val low: String,
    val close: String,
    val volume: String,
    val closeTime: Long,
    val quoteVolume: String,
    val tradeCount: Long,
    val takerBuyBaseVolume: String,
    val takerBuyQuoteVolume: String,
    val ignored: String
)