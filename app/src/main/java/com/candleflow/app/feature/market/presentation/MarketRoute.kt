package com.candleflow.app.feature.market.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.candleflow.app.core.data.network.observeNetworkChange
import com.candleflow.app.feature.market.presentation.events.MarketUiEvents

@Composable
fun MarketRoute(modifier: Modifier = Modifier) {

    val viewModel: MarketViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current.applicationContext

    LaunchedEffect(context, viewModel) {
        context.observeNetworkChange().collect { network ->
            if (network != null) {
                viewModel.onEvent(MarketUiEvents.OnChartNetworkAvailable)
            }
        }
    }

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