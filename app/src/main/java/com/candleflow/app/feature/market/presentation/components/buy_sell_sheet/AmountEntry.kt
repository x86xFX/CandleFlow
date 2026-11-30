package com.candleflow.app.feature.market.presentation.components.buy_sell_sheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.presentation.state.MarketUiState
import com.candleflow.app.feature.market.domain.models.TransactionType

@Composable
internal fun AmountEntry(
    uiState: MarketUiState,
    amount: TextFieldState,
    maxAvailable: Boolean,
    onUseMax: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val transactionItem = when (uiState.currentTransactionType) {
        TransactionType.BUY -> "USD"
        TransactionType.SELL -> "BTC"
    }
    val availableBalance = when (uiState.currentTransactionType) {
        TransactionType.BUY -> uiState.wallet?.usdBalance
        TransactionType.SELL -> uiState.wallet?.btcBalance
    }?.toPlainString() ?: "—"

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = when (uiState.currentTransactionType) {
                TransactionType.BUY -> "You spend"
                TransactionType.SELL -> "You sell"
            },
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = colors.onSurfaceVariant
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            state = amount,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.primaryContainer,
                unfocusedContainerColor = colors.primaryContainer,
                cursorColor = colors.primary
            ),
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            suffix = {
                Text(
                    text = transactionItem,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurfaceVariant
                )
            },
            textStyle = TextStyle(
                color = colors.onSurface,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            ),
            lineLimits = TextFieldLineLimits.SingleLine
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Available $availableBalance $transactionItem",
                fontSize = 11.sp,
                color = colors.onSurfaceVariant
            )

            Text(
                modifier = Modifier.clickable(
                    enabled = maxAvailable,
                    onClick = onUseMax
                ),
                text = "Use max",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (maxAvailable) colors.primary else colors.onSurfaceVariant
            )
        }
    }
}