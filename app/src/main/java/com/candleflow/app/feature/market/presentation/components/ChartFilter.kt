package com.candleflow.app.feature.market.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.core.presentation.theme.CandleFlowTheme

@Composable
fun ChartFilter(
    onFilterChange: (HistoryTime) -> Unit,
    modifier: Modifier = Modifier,
    currentTime: HistoryTime = HistoryTime.ONE_HOUR
) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(7.dp))
            .background(colors.primaryContainer)
            .padding(
                horizontal = 8.dp,
                vertical = 5.dp
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp, Alignment.CenterHorizontally)
    ) {
        HistoryTime.entries.forEach { time ->
            val isSelected = time == currentTime

            Text(
                modifier = Modifier.clickable(
                    onClick = { onFilterChange(time) },
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ),
                text = time.duration.uppercase(),
                maxLines = 1,
                fontSize = 11.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (isSelected) colors.onPrimaryContainer else colors.onSurfaceVariant
            )
        }
    }
}

@Preview
@Composable
private fun ChartFilterPreview() {
    CandleFlowTheme(darkTheme = true) {
        ChartFilter(onFilterChange = {})
    }
}