package com.candleflow.app.core.domain.repository

import com.candleflow.app.feature.market.domain.models.MarketTicker
import kotlinx.coroutines.flow.Flow

interface LiveTradeRepository {
    fun getTradeStream(): Flow<MarketTicker>
}