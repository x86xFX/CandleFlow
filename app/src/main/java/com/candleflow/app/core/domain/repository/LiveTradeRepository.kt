package com.candleflow.app.core.domain.repository

import com.candleflow.app.core.domain.models.TradeFeedState
import kotlinx.coroutines.flow.StateFlow

interface LiveTradeRepository {
    fun getTradeStream(): StateFlow<TradeFeedState>
}