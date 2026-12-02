package com.candleflow.app.feature.activity.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.candleflow.app.core.presentation.components.CommonTitle
import com.candleflow.app.feature.activity.presentation.components.EmptyActivityCard
import com.candleflow.app.feature.activity.presentation.components.TradeCardUi
import com.candleflow.app.feature.activity.presentation.state.ActivityUiState

@Composable
fun ActivityScreen(
    uiState: ActivityUiState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        CommonTitle(
            header = "Activity",
            description = "Your trades, saved on this device"
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = uiState.trades,
                key = { it.id }
            ) { trade ->
                TradeCardUi(
                    modifier = Modifier.fillMaxWidth(),
                    trade = trade
                )
            }

            if (uiState.trades.isEmpty()) {
                item {
                    EmptyActivityCard(
                        modifier = Modifier
                            .aspectRatio(1f)
                    )
                }
            }
        }
    }
}