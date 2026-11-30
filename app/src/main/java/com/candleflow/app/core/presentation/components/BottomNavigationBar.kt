package com.candleflow.app.core.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.R
import com.candleflow.app.core.presentation.theme.CandleFlowTheme
import com.candleflow.app.core.presentation.theme.TopBarLabelDark
import com.candleflow.app.core.presentation.theme.TopBarLabelLight

enum class BottomTab(
    val label: String,
    @DrawableRes val outlineIcon: Int,
    @DrawableRes val filledIcon: Int
) {
    Market(
        label = "Market",
        outlineIcon = R.drawable.ic_market,
        filledIcon = R.drawable.ic_market_filled
    ),
    Portfolio(
        label = "Portfolio",
        outlineIcon = R.drawable.ic_portfolio,
        filledIcon = R.drawable.ic_portfolio_filled
    ),
    Activity(
        label = "Activity",
        outlineIcon = R.drawable.ic_activity,
        filledIcon = R.drawable.ic_activity_filled
    )
}

@Composable
fun BottomNavigationBar(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val inactiveColor = if (colors.surface.luminance() > 0.5f) {
        TopBarLabelDark
    } else {
        TopBarLabelLight
    }

    Column(
        modifier = modifier.fillMaxWidth()) {

        NavigationBar(
            containerColor = colors.surface,
            tonalElevation = 0.dp
        ) {
            BottomTab.entries.forEach { tab ->
                val selected = tab == selectedTab
                NavigationBarItem(
                    selected = selected,
                    onClick = { onTabSelected(tab) },
                    icon = {
                        Icon(
                            painter = painterResource(if (selected) tab.filledIcon else tab.outlineIcon),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    label = {
                        Text(
                            text = tab.label,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium
                        )
                    },
                    alwaysShowLabel = true,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = colors.primary,
                        selectedTextColor = colors.primary,
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = inactiveColor,
                        unselectedTextColor = inactiveColor
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomNavigationBarPreview() {
    CandleFlowTheme(darkTheme = false) {
        BottomNavigationBar(
            selectedTab = BottomTab.Market,
            onTabSelected = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BottomNavigationBarDarkPreview() {
    CandleFlowTheme(darkTheme = true) {
        BottomNavigationBar(
            selectedTab = BottomTab.Portfolio,
            onTabSelected = {},
        )
    }
}