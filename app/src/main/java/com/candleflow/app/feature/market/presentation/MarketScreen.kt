package com.candleflow.app.feature.market.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.presentation.components.MarketPreviewDetails
import com.candleflow.app.feature.market.presentation.components.PriceChart
import com.candleflow.app.feature.market.presentation.models.MarketConnectionStatus
import com.candleflow.app.feature.market.presentation.models.MarketPreviewUiModel
import com.candleflow.app.feature.market.presentation.models.PriceTrend
import com.candleflow.app.feature.market.presentation.state.MarketUiState
import com.candleflow.app.ui.theme.CandleFlowTheme
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import java.math.BigDecimal

@Composable
fun MarketScreen(
    uiState: MarketUiState,
    onFilterChange: (HistoryTime) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        uiState.preview?.let { MarketPreviewDetails(data = it) }

        PriceChart(
            candles = uiState.candles,
            currentFilter = uiState.currentFilter,
            onFilterChange = onFilterChange
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MarketScreenPreview() {
    val prices = persistentListOf(
        listOf("76040", "76100", "75900", "75940"),
        listOf("75940", "76020", "75850", "75990"),
        listOf("75990", "76200", "75950", "76130"),
        listOf("76130", "76180", "76000", "76050"),
        listOf("76050", "76100", "75870", "75920"),
        listOf("75920", "76080", "75890", "76030")
    )
    val candles = prices.mapIndexed { index, values ->
        val openTime = 1_794_020_400_000L + index * 3_600_000L
        MarketCandle(
            openTime = openTime,
            closeTime = openTime + 3_599_999L,
            open = BigDecimal(values[0]),
            high = BigDecimal(values[1]),
            low = BigDecimal(values[2]),
            close = BigDecimal(values[3])
        )
    }.toPersistentList()

    CandleFlowTheme {
        MarketScreen(
            uiState = MarketUiState(
                preview = MarketPreviewUiModel(
                    priceText = "96,053",
                    changeText = "2.56",
                    trend = PriceTrend.UP,
                    connectionStatus = MarketConnectionStatus.LIVE
                ),
                candles = candles
            ),
            onFilterChange = {}
        )
    }
}