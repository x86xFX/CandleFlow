package com.candleflow.app.feature.activity.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.candleflow.app.feature.portfolio.presentation.ActivityViewModel

@Composable
fun ActivityRoute(modifier: Modifier = Modifier) {
    val viewmodel: ActivityViewModel = hiltViewModel()
    val uiState by viewmodel.uiState.collectAsStateWithLifecycle()

    ActivityScreen(
        modifier = modifier,
        uiState = uiState
    )
}