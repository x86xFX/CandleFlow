package com.candleflow.app.feature.market.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.candleflow.app.feature.market.data.local.entities.TradeEntity
import com.candleflow.app.feature.market.data.local.entities.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MarketDao {
    @Query("SELECT * FROM wallet WHERE id = 1")
    fun getWallet(): Flow<WalletEntity>

    @Query("SELECT * FROM wallet WHERE id = 1")
    suspend fun getWalletDetails(): WalletEntity?

    @Query("SELECT * FROM trades ORDER BY purchasedAtMillis DESC, id DESC")
    fun getTrades(): Flow<List<TradeEntity>>

    @Update
    suspend fun updateWallet(walletEntity: WalletEntity): Int

    @Insert
    suspend fun insertTrade(tradeEntity: TradeEntity): Long
}