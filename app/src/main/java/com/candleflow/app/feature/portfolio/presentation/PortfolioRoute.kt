package com.candleflow.app.feature.portfolio.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.candleflow.app.feature.portfolio.presentation.state.PortfolioUiState

@Composable
fun PortfolioRoute(
    modifier: Modifier = Modifier
) {
    val viewModel: PortfolioViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PortfolioScreen(
        modifier = modifier,
        uiState = uiState
    )
}