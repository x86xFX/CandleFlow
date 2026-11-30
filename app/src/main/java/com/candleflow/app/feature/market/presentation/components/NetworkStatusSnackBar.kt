package com.candleflow.app.feature.market.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus
import com.candleflow.app.core.presentation.util.alertDescription
import com.candleflow.app.core.presentation.util.alertLabel

@Composable
fun NetworkStatusSnackBar(
    status: MarketConnectionStatus?,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val (containerColor, contentColor) = when(status) {
        MarketConnectionStatus.RECONNECTING -> colors.tertiaryContainer to colors.onTertiaryContainer
        MarketConnectionStatus.OFFLINE -> colors.errorContainer to colors.onErrorContainer
        else -> Color.Unspecified to Color.Unspecified
    }

    AnimatedVisibility(
        visible = status != null && status != MarketConnectionStatus.LIVE
    ) {
        Column(modifier = modifier) {
            if (status == MarketConnectionStatus.RECONNECTING) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(containerColor),
                    color = colors.onTertiaryContainer,
                    trackColor = Color.Transparent
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 52.dp)
                    .background(containerColor)
                    .padding(horizontal = 22.dp, vertical = 8.dp)
            ) {
                Text(
                    text = status.alertLabel,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    color = contentColor
                )

                Text(
                    text = status.alertDescription,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    color = contentColor
                )
            }
        }
    }
}