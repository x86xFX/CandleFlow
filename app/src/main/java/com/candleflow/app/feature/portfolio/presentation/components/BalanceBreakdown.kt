package com.candleflow.app.feature.portfolio.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.core.presentation.theme.CandleFlowTheme
import java.math.BigDecimal

@Composable
internal fun BalanceBreakdown(
    usdBalance: BigDecimal,
    btcAmount: BigDecimal,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = "Wallet balances",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold
        )

        Breakdown(
            modifier = Modifier.fillMaxWidth(),
            label = "USD balance",
            value = "$ $usdBalance"
        )

        Breakdown(
            modifier = Modifier.fillMaxWidth(),
            label = "BTC holdings",
            value = "${btcAmount.toPlainString()} BTC"
        )
    }
}

@Composable
private fun Breakdown(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .defaultMinSize(minHeight = 44.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal
        )

        Text(
            text = value,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BalanceBreakdownPreview() {
    CandleFlowTheme(darkTheme = false) {
        BalanceBreakdown(
            usdBalance = BigDecimal(5403.00),
            btcAmount = BigDecimal(0.000002325)
        )
    }
}