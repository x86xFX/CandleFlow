package com.candleflow.app.feature.market.domain.usecases

import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.domain.repository.BinanceCryptoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetCandlesUseCase(private val repo: BinanceCryptoRepository) {

    suspend operator fun invoke(interval: HistoryTime): Result<List<MarketCandle>> {
        return repo.getCandles(interval = interval)
    }
}