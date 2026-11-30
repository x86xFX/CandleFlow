package com.candleflow.app.feature.market.presentation.components.buy_sell_sheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.presentation.state.MarketUiState

@Composable
internal fun OrderSummary(
    currentTransactionType: TransactionType,
    balanceData: MarketUiState.BalanceData,
    executionPrice: String
) {
    val label = when (currentTransactionType) {
        TransactionType.BUY -> "BTC you receive"
        TransactionType.SELL -> "USD you receive"
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            "ORDER SUMMARY",
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OrderDetailRow(
            label = label,
            value = balanceData.receiveAmount.toPlainString()
        )

        OrderDetailRow(
            label = "Execution price",
            value = executionPrice
        )
    }
}