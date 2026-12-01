package com.candleflow.app.core.domain.usecases

import com.candleflow.app.feature.market.domain.models.Wallet
import com.candleflow.app.core.domain.repository.CandleFlowLocalRepository
import kotlinx.coroutines.flow.Flow

class GetWalletUseCase(
    private val repo: CandleFlowLocalRepository
) {
    operator fun invoke(): Flow<Wallet> = repo.getWallet()
}