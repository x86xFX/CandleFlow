package com.candleflow.app.feature.portfolio.domain.usecases

import com.candleflow.app.core.domain.models.Trade
import com.candleflow.app.core.domain.repository.CandleFlowLocalRepository
import kotlinx.coroutines.flow.Flow

class GetTradesUseCase(private val repo: CandleFlowLocalRepository) {

    operator fun invoke(): Flow<List<Trade>> {
        return repo.getTrades()
    }
}