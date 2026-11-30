package com.candleflow.app.feature.market.data.mapper

import com.candleflow.app.feature.market.data.local.entities.TradeEntity
import com.candleflow.app.feature.market.domain.models.Trade
import java.math.BigDecimal

fun TradeEntity.toTrade(): Trade {
    return Trade(
        id = id,
        type = type,
        btcQuantity = BigDecimal(btcQuantity),
        usdAmount = BigDecimal(usdAmount),
        purchasedTimeLiveUSDPrice = BigDecimal(purchasedTimeLiveUSDPrice),
        purchasedAtMillis = purchasedAtMillis,
        usdBalanceAfterPurchase = BigDecimal(usdBalanceAfterPurchase),
        btcBalanceAfterPurchase = BigDecimal(btcBalanceAfterPurchase)
    )
}

fun Trade.toTradeEntity(): TradeEntity {
    return TradeEntity(
        type = type,
        btcQuantity = btcQuantity.toPlainString(),
        usdAmount = usdAmount.toPlainString(),
        purchasedTimeLiveUSDPrice = purchasedTimeLiveUSDPrice.toPlainString(),
        purchasedAtMillis = purchasedAtMillis,
        usdBalanceAfterPurchase = usdBalanceAfterPurchase.toPlainString(),
        btcBalanceAfterPurchase = btcBalanceAfterPurchase.toPlainString()
    )
}