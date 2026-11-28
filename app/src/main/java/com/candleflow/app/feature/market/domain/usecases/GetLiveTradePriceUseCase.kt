package com.candleflow.app.feature.market.domain.usecases

import com.candleflow.app.feature.market.domain.models.MarketTicker
import com.candleflow.app.feature.market.domain.repository.BinanceCryptoRepository
import kotlinx.coroutines.flow.Flow

class GetLiveTradePriceUseCase(private val repo: BinanceCryptoRepository) {
    operator fun invoke(): Flow<MarketTicker> = repo.getTradeStream()
}