package com.candleflow.app.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.R
import com.candleflow.app.core.presentation.theme.CandleFlowTheme
import com.candleflow.app.core.presentation.theme.TopBarLabelDark
import com.candleflow.app.core.presentation.theme.TopBarLabelLight

@Composable
fun AppTopBar(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val muted = if (colors.surface.luminance() > 0.5f) TopBarLabelDark else TopBarLabelLight

    Column(
        modifier = modifier
            .background(colors.surface)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(57.dp)
                .padding(horizontal = 22.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier.size(20.dp),
                    imageVector = ImageVector.vectorResource(R.drawable.ic_topbar_candle),
                    contentDescription = null,
                    tint = colors.primary
                )

                Text(
                    text = "CandleFlow",
                    color = colors.onSurface,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Text(
                text = "PAPER TRADING",
                color = muted,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        HorizontalDivider(
            thickness = 1.dp,
            color = colors.outlineVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarPreview() {
    CandleFlowTheme(darkTheme = false) {
        AppTopBar()
    }
}

@Preview(showBackground = true)
@Composable
private fun AppTopBarDarkPreview() {
    CandleFlowTheme(darkTheme = true) {
        AppTopBar()
    }
}