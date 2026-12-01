package com.candleflow.app.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.candleflow.app.feature.market.data.local.dao.MarketDao
import com.candleflow.app.feature.market.data.local.entities.TradeEntity
import com.candleflow.app.feature.market.data.local.entities.WalletEntity

@Database(
    entities = [
        WalletEntity::class,
        TradeEntity::class
    ],
    exportSchema = true,
    version = 1
)
abstract class CandleFlowDatabase : RoomDatabase() {
    abstract fun marketDao(): MarketDao
}