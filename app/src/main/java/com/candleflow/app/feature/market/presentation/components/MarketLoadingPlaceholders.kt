package com.candleflow.app.feature.market.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.candleflow.app.core.presentation.components.shimmerEffect

@Composable
fun MarketPreviewShimmer(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ShimmerBlock(Modifier.width(112.dp).height(12.dp))
            ShimmerBlock(Modifier.width(174.dp).height(26.dp))
        }
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ShimmerBlock(Modifier.width(125.dp).height(26.dp))
            ShimmerBlock(Modifier.width(96.dp).height(12.dp))
        }
    }
}

@Composable
fun PriceChartShimmer(modifier: Modifier = Modifier) {
    ShimmerBlock(modifier.fillMaxWidth().height(260.dp))
}

@Composable
private fun ShimmerBlock(modifier: Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .shimmerEffect()
    )
}