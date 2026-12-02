package com.candleflow.app.feature.market.domain.models

import com.candleflow.app.core.domain.models.Trade
import com.candleflow.app.core.domain.models.TransactionType
import com.candleflow.app.core.domain.models.Wallet
import java.math.BigDecimal
import java.math.RoundingMode

fun Wallet.calculateTrade(
    type: TransactionType,
    enteredAmount: BigDecimal,
    executionPrice: BigDecimal,
    executedAtMillis: Long
): Pair<Wallet, Trade> {

    require(enteredAmount.signum() > 0) { "Enter an amount greater than zero" }
    require(executionPrice.signum() > 0) { "A live price is unavailable" }

    val (btcQuantity, usdAmount) = when (type) {
        TransactionType.BUY -> {
            require(enteredAmount <= usdBalance) { "You don't have enough USD." }
            val quantity = enteredAmount.divide(executionPrice, 8, RoundingMode.DOWN)
            require(quantity.signum() > 0) { "Amount is too small to buy BTC" }
            quantity to enteredAmount
        }

        TransactionType.SELL -> {
            require(enteredAmount <= btcBalance) { "You don't have enough BTC." }
            val proceeds = enteredAmount.multiply(executionPrice).setScale(2, RoundingMode.DOWN)
            enteredAmount to proceeds
        }
    }

    val usdAfter = when (type) {
        TransactionType.BUY -> usdBalance.subtract(usdAmount)
        TransactionType.SELL -> usdBalance.add(usdAmount)
    }

    val btcAfter = when (type) {
        TransactionType.BUY -> btcBalance.add(btcQuantity)
        TransactionType.SELL -> btcBalance.subtract(btcQuantity)
    }

    return copy(usdBalance = usdAfter, btcBalance = btcAfter) to Trade(
        type = type,
        btcQuantity = btcQuantity,
        usdAmount = usdAmount,
        purchasedTimeLiveUSDPrice = executionPrice,
        purchasedAtMillis = executedAtMillis,
        usdBalanceAfterPurchase = usdAfter,
        btcBalanceAfterPurchase = btcAfter
    )
}