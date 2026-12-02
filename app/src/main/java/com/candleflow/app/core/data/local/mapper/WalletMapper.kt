package com.candleflow.app.core.data.local.mapper

import com.candleflow.app.core.data.local.entities.WalletEntity
import com.candleflow.app.core.domain.models.Wallet
import java.math.BigDecimal

fun WalletEntity.toWallet(): Wallet {
    return Wallet(
        id = id,
        usdBalance = BigDecimal(usdBalance),
        btcBalance = BigDecimal(btcBalance)
    )
}

fun Wallet.toWalletEntity(): WalletEntity {
    return WalletEntity(
        id = id,
        usdBalance = usdBalance.toPlainString(),
        btcBalance = btcBalance.toPlainString()
    )
}