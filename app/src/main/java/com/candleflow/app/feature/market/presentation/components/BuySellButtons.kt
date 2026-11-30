package com.candleflow.app.feature.market.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.core.presentation.theme.CandleFlowTheme
import com.candleflow.app.feature.market.domain.models.TransactionType

@Composable
fun BuySellButtons(
    onSheetOpen: (type: TransactionType) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val colors = MaterialTheme.colorScheme
    val buyText = if (enabled) "Buy BTC" else "Trading paused"
    val sellText = if (enabled) "Sell BTC" else "Unavailable"

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(7.dp),
            enabled = enabled,
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary,
                disabledContainerColor = colors.outlineVariant,
                disabledContentColor = colors.onSurfaceVariant
            ),
            onClick = { onSheetOpen(TransactionType.BUY) }
        ) {
            Text(
                text = buyText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp
            )
        }

        Button(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(7.dp),
            enabled = enabled,
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.surface,
                contentColor = colors.primary,
                disabledContainerColor = colors.outlineVariant,
                disabledContentColor = colors.onSurfaceVariant
            ),
            onClick = { onSheetOpen(TransactionType.SELL) }
        ) {
            Text(
                text = sellText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun BuySellButtonsPreview() {
    CandleFlowTheme {
        BuySellButtons(
            onSheetOpen = {}
        )
    }
}

@PreviewLightDark
@Composable
private fun BuySellButtonsDisabledPreview() {
    CandleFlowTheme {
        BuySellButtons(
            onSheetOpen = {},
            enabled = false
        )
    }
}