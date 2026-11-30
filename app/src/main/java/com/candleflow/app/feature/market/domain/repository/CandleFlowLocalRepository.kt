package com.candleflow.app.feature.market.domain.repository

import com.candleflow.app.feature.market.domain.models.Trade
import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.domain.models.Wallet
import kotlinx.coroutines.flow.Flow
import java.math.BigDecimal

interface CandleFlowLocalRepository {
    fun getWallet(): Flow<Wallet>
    fun getTrades(): Flow<List<Trade>>
    suspend fun completeTransaction(
        type: TransactionType,
        enteredAmount: BigDecimal,
        executionPrice: BigDecimal,
        executedAtMillis: Long
    )
}