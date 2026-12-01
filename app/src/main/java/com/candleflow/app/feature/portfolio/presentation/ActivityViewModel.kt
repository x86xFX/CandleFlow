package com.candleflow.app.feature.portfolio.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.candleflow.app.feature.activity.presentation.state.ActivityUiState
import com.candleflow.app.feature.portfolio.domain.usecases.GetTradesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ActivityViewModel @Inject constructor(
    getTradesUseCase: GetTradesUseCase
) : ViewModel() {

    val uiState = getTradesUseCase()
        .map { ActivityUiState(trades = it.toPersistentList()) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ActivityUiState()
        )
}