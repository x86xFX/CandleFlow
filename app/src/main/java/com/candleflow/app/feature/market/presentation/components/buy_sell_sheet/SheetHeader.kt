package com.candleflow.app.feature.market.presentation.components.buy_sell_sheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.R
import com.candleflow.app.feature.market.presentation.state.TransactionType

@Composable
internal fun SheetHeader(
    currentTransactionType: TransactionType,
    onDismissRequest: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                text = when (currentTransactionType) {
                    TransactionType.BUY -> "Buy Bitcoin"
                    TransactionType.SELL -> "Sell Bitcoin"
                },
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurface
            )
            Text(
                text = "Market order · paper trading",
                fontSize = 11.sp,
                color = colors.onSurfaceVariant
            )
        }
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_round_close),
            contentDescription = "Close order sheet",
            tint = colors.onSurfaceVariant,
            modifier = Modifier
                .size(40.dp)
                .clickable(onClick = onDismissRequest)
                .padding(8.dp)
        )
    }
}