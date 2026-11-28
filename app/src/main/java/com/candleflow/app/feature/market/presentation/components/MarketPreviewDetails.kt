package com.candleflow.app.feature.market.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus
import com.candleflow.app.feature.market.presentation.models.MarketPreviewUiModel
import com.candleflow.app.feature.market.presentation.models.PriceTrend
import com.candleflow.app.ui.theme.CandleFlowTheme

@Composable
fun MarketPreviewDetails(
    data: MarketPreviewUiModel,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "MARKET / BTC · USD",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 10.sp,
                color = colors.onSurfaceVariant
            )

            Text(
                text = "Bitcoin  BTC/USD",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 21.sp,
                color = colors.onSurface
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = data.priceText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 21.sp,
                color = colors.onSurface
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val (trendColor, arrow) = when (data.trend) {
                    PriceTrend.UP -> colors.primary to "↑"
                    PriceTrend.DOWN -> colors.error to "↓"
                    PriceTrend.FLAT -> colors.onSurfaceVariant to "-"
                }

                Text(
                    text = "$arrow ${data.changeText}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.sp,
                    color = trendColor
                )

                Text(
                    text = "· ${data.connectionStatus.label}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.sp,
                    color = if (data.connectionStatus == MarketConnectionStatus.LIVE)
                        trendColor
                    else colors.onSurfaceVariant
                )
            }
        }
    }
}

private val MarketConnectionStatus.label: String
    get() = when (this) {
        MarketConnectionStatus.LIVE -> "Live"
        MarketConnectionStatus.RECONNECTING -> "Reconnecting"
        MarketConnectionStatus.OFFLINE -> "Offline"
    }

@Preview(showBackground = true, name = "Market Raising")
@Composable
private fun MarketPreviewDetailsRaisingPreview() {
    CandleFlowTheme {
        MarketPreviewDetails(
            data = MarketPreviewUiModel(
                priceText = "96,053",
                changeText = "2.56",
                trend = PriceTrend.UP,
                connectionStatus = MarketConnectionStatus.LIVE
            )
        )
    }
}

@Preview(showBackground = true, name = "Market Falling")
@Composable
private fun MarketPreviewFallingPreview() {
    CandleFlowTheme {
        MarketPreviewDetails(
            data = MarketPreviewUiModel(
                priceText = "96,053",
                changeText = "2.56",
                trend = PriceTrend.UP,
                connectionStatus = MarketConnectionStatus.RECONNECTING
            )
        )
    }
}