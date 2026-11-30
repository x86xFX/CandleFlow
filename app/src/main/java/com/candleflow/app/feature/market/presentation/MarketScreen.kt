package com.candleflow.app.feature.market.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.TransactionType
import com.candleflow.app.feature.market.presentation.components.BuySellButtons
import com.candleflow.app.feature.market.presentation.components.MarketPreviewDetails
import com.candleflow.app.feature.market.presentation.components.MarketPreviewShimmer
import com.candleflow.app.feature.market.presentation.components.NetworkStatusSnackBar
import com.candleflow.app.feature.market.presentation.components.PriceChart
import com.candleflow.app.feature.market.presentation.components.buy_sell_sheet.BuySellSheet
import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus
import com.candleflow.app.feature.market.presentation.state.MarketUiState

@Composable
fun MarketScreen(
    uiState: MarketUiState,
    amount: TextFieldState,
    onFilterChange: (HistoryTime) -> Unit,
    onTransactionSheetOpen: (type: TransactionType) -> Unit,
    onTransaction: () -> Unit,
    onDismissTransactionSheet: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        NetworkStatusSnackBar(status = uiState.liveData?.connectionStatus)

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (uiState.liveData == null) {
                MarketPreviewShimmer()
            } else {
                MarketPreviewDetails(data = uiState.liveData)
            }

            PriceChart(
                candles = uiState.candles,
                isLoading = uiState.isCandleLoading,
                currentFilter = uiState.currentFilter,
                onFilterChange = onFilterChange
            )

            BuySellButtons(
                onSheetOpen = { onTransactionSheetOpen(it) },
                enabled = uiState.liveData?.connectionStatus == MarketConnectionStatus.LIVE
            )
        }
    }

    if (uiState.isTransactionSheetOpen) {
        BuySellSheet(
            uiState = uiState,
            amount = amount,
            onDismissRequest = onDismissTransactionSheet,
            onTransaction = onTransaction
        )
    }
}