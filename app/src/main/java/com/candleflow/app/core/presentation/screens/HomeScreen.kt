package com.candleflow.app.core.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.candleflow.app.feature.market.presentation.MarketRoute
import com.candleflow.app.core.presentation.components.AppTopBar
import com.candleflow.app.core.presentation.components.BottomNavigationBar
import com.candleflow.app.core.presentation.components.BottomTab
import com.candleflow.app.feature.activity.presentation.ActivityRoute
import com.candleflow.app.feature.portfolio.presentation.PortfolioRoute

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf(BottomTab.Market) }

    Scaffold(
        modifier = modifier,
        topBar = { AppTopBar() },
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                BottomTab.Market -> MarketRoute()
                BottomTab.Portfolio -> PortfolioRoute()
                BottomTab.Activity -> ActivityRoute()
            }
        }
    }
}