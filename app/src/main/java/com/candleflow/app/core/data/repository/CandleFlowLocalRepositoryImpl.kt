package com.candleflow.app.core.data.repository

import androidx.room.withTransaction
import com.candleflow.app.core.data.local.CandleFlowDatabase
import com.candleflow.app.core.data.local.dao.MarketAndTradeDao
import com.candleflow.app.core.data.local.entities.WalletEntity
import com.candleflow.app.core.data.local.mapper.toTrade
import com.candleflow.app.core.data.local.mapper.toTradeEntity
import com.candleflow.app.core.data.local.mapper.toWallet
import com.candleflow.app.core.data.local.mapper.toWalletEntity
import com.candleflow.app.core.domain.models.Trade
import com.candleflow.app.core.domain.models.TransactionType
import com.candleflow.app.core.domain.models.Wallet
import com.candleflow.app.feature.market.domain.models.calculateTrade
import com.candleflow.app.core.domain.repository.CandleFlowLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

class CandleFlowLocalRepositoryImpl(
    private val database: CandleFlowDatabase
) : CandleFlowLocalRepository {
    private val marketAndTradeDao: MarketAndTradeDao = database.marketDao()

    override fun getWallet(): Flow<Wallet> {
        return marketAndTradeDao
            .getWallet()
            .map(WalletEntity::toWallet)
    }

    override fun getTrades(): Flow<List<Trade>> {
        return marketAndTradeDao.getTrades().map { trades -> trades.map { it.toTrade() } }
    }

    override suspend fun completeTransaction(
        type: TransactionType,
        enteredAmount: BigDecimal,
        executionPrice: BigDecimal,
        executedAtMillis: Long
    ) {
        database.withTransaction {
            val wallet = marketAndTradeDao.getWalletDetails()?.toWallet() ?: throw Exception()
            val (updatedWallet, trade) = wallet.calculateTrade(
                type = type,
                enteredAmount = enteredAmount,
                executionPrice = executionPrice,
                executedAtMillis = executedAtMillis
            )

            val updatedRows = marketAndTradeDao.updateWallet(updatedWallet.toWalletEntity())
            check(updatedRows == 1) { "Transaction failed" }

            marketAndTradeDao.insertTrade(trade.toTradeEntity())
        }
    }
}