package com.candleflow.app.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.candleflow.app.feature.market.presentation.MarketRoute
import com.candleflow.app.ui.components.AppTopBar
import com.candleflow.app.ui.components.BottomNavigationBar
import com.candleflow.app.ui.components.BottomTab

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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(22.dp)
        ) {
            item {
                when (selectedTab) {
                    BottomTab.Market -> MarketRoute()
                    BottomTab.Portfolio -> Text("Portfolio")
                    BottomTab.Activity -> Text("Activity")
                }
            }
        }
    }
}
