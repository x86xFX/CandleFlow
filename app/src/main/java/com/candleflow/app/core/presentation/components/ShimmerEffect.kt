package com.candleflow.app.core.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.candleflow.app.core.presentation.theme.CandleFlowTheme

@Composable
fun Modifier.shimmerEffect(
    repeatMode: RepeatMode = RepeatMode.Restart,
    initialValue: Float = 0f,
    targetValue: Float = 500f,
    durationMillis: Int = 1500,
    colors: List<Color> = listOf(
        MaterialTheme.colorScheme.surfaceVariant,
        MaterialTheme.colorScheme.outlineVariant,
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.14f),
        MaterialTheme.colorScheme.surfaceVariant
    )
): Modifier {

    val transition = rememberInfiniteTransition(label = "ShimmerLoadingTransition")
    val translateAnimation by transition.animateFloat(
        initialValue = initialValue,
        targetValue = targetValue,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = durationMillis,
                easing = LinearEasing
            ),
            repeatMode = repeatMode
        ),
        label = "ShimmerLoadingTranslate"
    )

    return drawBehind {
        drawRect(
            brush = Brush.linearGradient(
                colors = colors,
                start = Offset(
                    x = translateAnimation,
                    y = translateAnimation
                ),
                end = Offset(
                    x = translateAnimation + 100f,
                    y = translateAnimation + 100f
                )
            )
        )
    }
}

@PreviewLightDark
@Composable
private fun ShimmerPreview() {
    CandleFlowTheme {
        Box(
            modifier = Modifier
                .height(40.dp)
                .width(150.dp)
                .clip(RoundedCornerShape(8.dp))
                .shimmerEffect()
        )
    }
}