package com.candleflow.app.feature.market.domain.usecases

import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.domain.repository.CandleFlowLocalRepository
import java.math.BigDecimal

class CompleteTransactionUseCase(
    private val repo: CandleFlowLocalRepository
) {

    suspend operator fun invoke(
        enteredAmount: BigDecimal,
        type: TransactionType,
        executionPrice: BigDecimal,
        executedAtMillis: Long
    ) {
        repo.completeTransaction(
            type = type,
            enteredAmount = enteredAmount,
            executionPrice = executionPrice,
            executedAtMillis = executedAtMillis
        )
    }
}