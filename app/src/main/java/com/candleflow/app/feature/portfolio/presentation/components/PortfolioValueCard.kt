package com.candleflow.app.feature.portfolio.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.core.presentation.theme.CandleFlowTheme
import kotlinx.coroutines.delay
import java.text.NumberFormat
import java.math.BigDecimal
import java.math.RoundingMode
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

@Composable
internal fun PortfolioValueCard(
    totalValuation: BigDecimal,
    modifier: Modifier = Modifier
) {
    var previousValue by remember { mutableStateOf<BigDecimal?>(null) }
    var priceDirection by remember { mutableIntStateOf(0) }

    LaunchedEffect(totalValuation) {
        priceDirection = previousValue?.let { totalValuation.compareTo(it) } ?: 0
        previousValue = totalValuation

        if (priceDirection != 0) {
            delay(800.milliseconds)
            priceDirection = 0
        }
    }

    val valueColor by animateColorAsState(
        targetValue = when (priceDirection) {
            1 -> MaterialTheme.colorScheme.primary
            -1 -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.onSurface
        },
        label = "portfolioValueColor"
    )

    val formattedValue = remember(totalValuation) {
        NumberFormat.getCurrencyInstance(Locale.US).apply {
            minimumFractionDigits = 2
            maximumFractionDigits = 2
            roundingMode = RoundingMode.HALF_UP
        }.format(totalValuation)
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(
                horizontal = 18.dp,
                vertical = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "TOTAL PORTFOLIO VALUE",
            maxLines = 1,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = formattedValue,
            maxLines = 1,
            fontSize = 29.sp,
            fontWeight = FontWeight.SemiBold,
            color = valueColor,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = "USD balance + BTC × Live price",
            maxLines = 1,
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@PreviewLightDark
@Composable
private fun PortfolioValueCardPreview() {
    CandleFlowTheme {
        PortfolioValueCard(totalValuation = BigDecimal(1000.00))
    }
}
