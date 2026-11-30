package com.candleflow.app.feature.market.domain.usecases

import com.candleflow.app.feature.market.domain.models.Wallet
import com.candleflow.app.feature.market.domain.repository.CandleFlowLocalRepository
import kotlinx.coroutines.flow.Flow

class GetWalletUseCase(
    private val repo: CandleFlowLocalRepository
) {
    operator fun invoke(): Flow<Wallet> = repo.getWallet()
}