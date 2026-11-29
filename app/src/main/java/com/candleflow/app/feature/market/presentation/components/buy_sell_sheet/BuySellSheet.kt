package com.candleflow.app.feature.market.presentation.components.buy_sell_sheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.presentation.state.MarketUiState
import com.candleflow.app.feature.market.presentation.state.TransactionType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BuySellSheet(
    uiState: MarketUiState,
    amount: TextFieldState,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    onReviewClick: () -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    )

    ModalBottomSheet(
        modifier = modifier,
        sheetState = sheetState,
        onDismissRequest = onDismissRequest,
        containerColor = colors.surface,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        dragHandle = { BottomSheetDefaults.DragHandle(color = colors.outlineVariant) }
    ) {
        BuySellSheetContent(
            uiState = uiState,
            amount = amount,
            onDismissRequest = onDismissRequest,
            onReviewClick = onReviewClick
        )
    }
}

@Composable
private fun BuySellSheetContent(
    uiState: MarketUiState,
    amount: TextFieldState,
    onDismissRequest: () -> Unit,
    onReviewClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp)
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(11.dp)
    ) {
        SheetHeader(
            currentTransactionType = uiState.currentTransactionType,
            onDismissRequest = onDismissRequest
        )

        uiState.livePrice?.let { CurrentPrice(data = it) }

        AmountEntry(
            uiState = uiState,
            amount = amount,
            maxAvailable = true,
            onUseMax = {}
        )

        OrderSummary(
            currentTransactionType = uiState.currentTransactionType,
            receiveAmount = "${uiState.receiveAmount}",
            executionPrice = uiState.livePrice?.priceText ?: ""
        )

        PurchaseSummery(
            usdBalance = uiState.balancePreview?.currencyAmount.toString(),
            btcBalance = uiState.balancePreview?.currencyAmount.toString()
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp),
            onClick = onReviewClick,
            shape = RoundedCornerShape(8.dp),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = when (uiState.currentTransactionType) {
                    TransactionType.BUY -> "Review buy order"
                    TransactionType.SELL -> "Review sell order"
                },
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
