package com.candleflow.app.feature.activity.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.domain.models.Trade
import com.candleflow.app.core.domain.models.TransactionType

@Composable
internal fun TradeCardUi(
    trade: Trade,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val transactionUSD = trade.usdAmount.toPlainString()

        TradeBreakdown(
            modifier = Modifier.fillMaxWidth(),
            label = if (trade.type == TransactionType.BUY) "Buy BTC" else "Sell BTC",
            valueLabel = if (trade.type == TransactionType.BUY)
                "-$$transactionUSD" else "+$$transactionUSD",
            isTitle = true,
            titleValueColor = when(trade.type) {
                TransactionType.BUY -> MaterialTheme.colorScheme.error
                TransactionType.SELL -> MaterialTheme.colorScheme.primary
            }
        )

        TradeBreakdown(
            modifier = Modifier.fillMaxWidth(),
            label = "${trade.btcQuantity.toPlainString()} BTC",
            valueLabel = trade.purchasedAtMillis.toReadableTradeDate(),
            isSubHeader = true
        )

        TradeBreakdown(
            modifier = Modifier.fillMaxWidth(),
            label = if (trade.type == TransactionType.BUY) "Bought at" else "Sold at",
            valueLabel = "${trade.purchasedTimeLiveUSDPrice.toPlainString()} / BTC"
        )

        TradeBreakdown(
            modifier = Modifier.fillMaxWidth(),
            label = "After trade",
            valueLabel = "${trade.usdBalanceAfterPurchase.toPlainString()} · ${trade.btcBalanceAfterPurchase.toPlainString()}"
        )
    }
}

@Composable
private fun TradeBreakdown(
    label: String,
    valueLabel: String,
    modifier: Modifier = Modifier,
    isTitle: Boolean = false,
    isSubHeader: Boolean = false,
    titleValueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontWeight = if (isTitle) {
                FontWeight.SemiBold
            } else if (isSubHeader) FontWeight.Medium else FontWeight.Normal,
            color = if (isTitle) colors.onSurface else colors.onSurfaceVariant,
            fontSize =  if (isTitle) 15.sp else if (isSubHeader) 12.sp else 11.sp
        )

        Text(
            text = valueLabel,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontWeight = if (isTitle) {
                FontWeight.SemiBold
            } else if (isSubHeader) FontWeight.Medium else FontWeight.Normal,
            color = if (isTitle) titleValueColor else colors.onSurfaceVariant,
            fontSize =  if (isTitle) 15.sp else if (isSubHeader) 12.sp else 11.sp
        )
    }
}
