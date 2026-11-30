package com.candleflow.app.feature.market.data.repository

import androidx.room.withTransaction
import com.candleflow.app.core.data.CandleFlowDatabase
import com.candleflow.app.feature.market.data.local.dao.MarketDao
import com.candleflow.app.feature.market.data.local.entities.WalletEntity
import com.candleflow.app.feature.market.data.mapper.toTrade
import com.candleflow.app.feature.market.data.mapper.toTradeEntity
import com.candleflow.app.feature.market.data.mapper.toWallet
import com.candleflow.app.feature.market.data.mapper.toWalletEntity
import com.candleflow.app.feature.market.domain.models.Trade
import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.domain.models.Wallet
import com.candleflow.app.feature.market.domain.models.calculateTrade
import com.candleflow.app.feature.market.domain.repository.CandleFlowLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal

class CandleFlowLocalRepositoryImpl(
    private val database: CandleFlowDatabase
) : CandleFlowLocalRepository {
    private val marketDao: MarketDao = database.marketDao()

    override fun getWallet(): Flow<Wallet> {
        return marketDao
            .getWallet()
            .map(WalletEntity::toWallet)
    }

    override fun getTrades(): Flow<List<Trade>> {
        return marketDao.getTrades().map { trades -> trades.map { it.toTrade() } }
    }

    override suspend fun completeTransaction(
        type: TransactionType,
        enteredAmount: BigDecimal,
        executionPrice: BigDecimal,
        executedAtMillis: Long
    ) {
        database.withTransaction {
            val wallet = marketDao.getWalletDetails()?.toWallet() ?: throw Exception()
            val (updatedWallet, trade) = wallet.calculateTrade(
                type = type,
                enteredAmount = enteredAmount,
                executionPrice = executionPrice,
                executedAtMillis = executedAtMillis
            )

            val updatedRows = marketDao.updateWallet(updatedWallet.toWalletEntity())
            check(updatedRows == 1) { "Transaction failed" }

            marketDao.insertTrade(trade.toTradeEntity())
        }
    }
}