package com.candleflow.app.core.domain.usecases

import com.candleflow.app.core.domain.repository.LiveTradeRepository
import com.candleflow.app.feature.market.domain.models.MarketTicker
import kotlinx.coroutines.flow.Flow

class GetLiveTradePriceUseCase(private val repo: LiveTradeRepository) {
    operator fun invoke(): Flow<MarketTicker> = repo.getTradeStream()
}