package com.candleflow.app.feature.portfolio.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.candleflow.app.core.presentation.components.shimmerEffect
import com.candleflow.app.feature.market.presentation.components.NetworkStatusSnackBar
import com.candleflow.app.feature.portfolio.presentation.components.BalanceBreakdown
import com.candleflow.app.feature.portfolio.presentation.components.MarketDetails
import com.candleflow.app.core.presentation.components.CommonTitle
import com.candleflow.app.feature.portfolio.presentation.components.PortfolioValueCard
import com.candleflow.app.feature.portfolio.presentation.state.PortfolioUiState

@Composable
fun PortfolioScreen(
    uiState: PortfolioUiState,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        NetworkStatusSnackBar(status = uiState.connectionState)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(19.dp)
        ) {
            CommonTitle(
                header = "Portfolio",
                description = "Locally stored portfolio"
            )

            if (uiState.totalValuation == null) {
                Box(
                    modifier = Modifier
                        .height(104.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .shimmerEffect()
                )

            } else {
                PortfolioValueCard(
                    modifier = Modifier.fillMaxWidth(),
                    totalValuation = uiState.totalValuation
                )
            }

            if (uiState.wallet != null && uiState.liveBTCValue != null) {
                BalanceBreakdown(
                    modifier = Modifier.fillMaxWidth(),
                    usdBalance = uiState.wallet.usdBalance,
                    btcAmount = uiState.wallet.btcBalance
                )

                MarketDetails(
                    modifier = Modifier.fillMaxWidth(),
                    liveBtcValue = uiState.liveBTCValue,
                    currentBTCHolds = uiState.wallet.btcBalance
                )
            }
        }
    }
}