package com.candleflow.app.feature.market.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.candleflow.app.feature.market.presentation.events.MarketUiEvents

@Composable
fun MarketRoute(modifier: Modifier = Modifier) {

    val viewModel: MarketViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MarketScreen(
        modifier = modifier,
        uiState = uiState,
        amount = viewModel.amount,
        onFilterChange = {
            viewModel.onEvent(MarketUiEvents.OnChartFilterChange(it))
        },
        onDismissTransactionSheet = {
            viewModel.onEvent(MarketUiEvents.OnDismissTransactionSheet)
        },
        onTransactionSheetOpen = {
            viewModel.onEvent(MarketUiEvents.OnOpenTransactionSheet(it))
        },
        onTransaction = {
            viewModel.onEvent(MarketUiEvents.OnTransaction)
        }
    )
}