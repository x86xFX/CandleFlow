package com.candleflow.app.feature.market.domain.repository

import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketTicker
import kotlinx.coroutines.flow.Flow

interface BinanceCryptoRepository {
    suspend fun getCandles(interval: HistoryTime): Result<List<MarketCandle>>

    fun getTradeStream(): Flow<MarketTicker>
}
