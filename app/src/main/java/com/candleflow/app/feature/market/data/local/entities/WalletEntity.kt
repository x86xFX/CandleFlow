package com.candleflow.app.feature.market.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallet")
data class WalletEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 1,
    val usdBalance: String,
    val btcBalance: String
)