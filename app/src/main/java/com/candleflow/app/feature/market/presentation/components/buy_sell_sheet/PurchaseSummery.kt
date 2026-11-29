package com.candleflow.app.feature.market.presentation.components.buy_sell_sheet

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun PurchaseSummery(
    usdBalance: String,
    btcBalance: String
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(colors.primaryContainer)
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = "BALANCE AFTER ORDER",
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.onPrimaryContainer
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "USD  $usdBalance",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = colors.onPrimaryContainer
            )

            Text(
                text = "BTC  $btcBalance",
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = colors.onPrimaryContainer
            )
        }
    }
}