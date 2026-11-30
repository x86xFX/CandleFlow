package com.candleflow.app.feature.market.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.candleflow.app.feature.market.data.local.converters.TransactionTypeConverter
import com.candleflow.app.feature.market.domain.models.TransactionType

@Entity(tableName = "trades")
@TypeConverters(TransactionTypeConverter::class)
data class TradeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: TransactionType,
    val btcQuantity: String,
    val usdAmount: String,
    val purchasedTimeLiveUSDPrice: String,
    val purchasedAtMillis: Long,
    val usdBalanceAfterPurchase: String,
    val btcBalanceAfterPurchase: String
)