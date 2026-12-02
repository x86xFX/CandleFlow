package com.candleflow.app.feature.market.domain.repository

import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.domain.models.HistoryTime

interface RemoteCandleRepository {
    suspend fun getCandles(interval: HistoryTime): Result<List<MarketCandle>>
}
