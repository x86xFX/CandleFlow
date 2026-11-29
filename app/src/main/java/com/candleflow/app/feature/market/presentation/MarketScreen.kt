package com.candleflow.app.feature.market.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.candleflow.app.feature.market.domain.models.HistoryTime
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
    modifier: Modifier = Modifier
) {
    var isOpenBuySellSheet by rememberSaveable { mutableStateOf(false) }
    var isBuyOrder by rememberSaveable { mutableStateOf(true) }

    Column(modifier = modifier.fillMaxSize()) {
        NetworkStatusSnackBar(status = uiState.livePrice?.connectionStatus)

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (uiState.livePrice == null) {
                MarketPreviewShimmer()
            } else {
                MarketPreviewDetails(data = uiState.livePrice)
            }

            PriceChart(
                candles = uiState.candles,
                isLoading = uiState.isCandleLoading,
                currentFilter = uiState.currentFilter,
                onFilterChange = onFilterChange
            )

            BuySellButtons(
                onSellClicked = {
                    isBuyOrder = false
                    isOpenBuySellSheet = true
                },
                onBuyClicked = {
                    isBuyOrder = true
                    isOpenBuySellSheet = true
                },
                enabled = uiState.livePrice?.connectionStatus == MarketConnectionStatus.LIVE
            )
        }
    }

    if (isOpenBuySellSheet) {
        BuySellSheet(
            uiState = uiState,
            amount = amount,
            onDismissRequest = { isOpenBuySellSheet = false }
        )
    }
}