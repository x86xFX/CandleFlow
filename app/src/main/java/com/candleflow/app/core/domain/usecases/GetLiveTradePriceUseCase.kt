package com.candleflow.app.core.domain.usecases

import com.candleflow.app.core.domain.models.TradeFeedState
import com.candleflow.app.core.domain.repository.LiveTradeRepository
import kotlinx.coroutines.flow.StateFlow

class GetLiveTradePriceUseCase(private val repo: LiveTradeRepository) {
    operator fun invoke(): StateFlow<TradeFeedState> = repo.getTradeStream()
}