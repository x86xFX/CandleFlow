package com.candleflow.app.feature.market.presentation.components

import android.icu.text.SimpleDateFormat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberAxisGuidelineComponent
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberAxisLabelComponent
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianLayerRangeProvider
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianValueFormatter
import com.patrykandpatrick.vico.compose.cartesian.data.candlestickModel
import com.patrykandpatrick.vico.compose.cartesian.layer.CandlestickCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.absolute
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberCandlestickCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.common.Fill
import com.patrykandpatrick.vico.compose.common.component.rememberLineComponent
import kotlinx.collections.immutable.PersistentList
import java.util.Date
import java.util.Locale

private const val HOUR_MS = 3_600_000L
private const val VISIBLE_CANDLE_COUNT = 30

@Composable
fun PriceChart(
    candles: PersistentList<MarketCandle>,
    currentFilter: HistoryTime,
    onFilterChange: (HistoryTime) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Price chart",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = colors.onBackground
            )

            if (candles.isNotEmpty()) {
                ChartFilter(
                    currentTime = currentFilter,
                    onFilterChange = onFilterChange
                )
            }
        }

        if (candles.isNotEmpty()) {
            val modelProducer = remember { CartesianChartModelProducer() }
            val orderedCandles = remember(candles) {
                candles.sortedBy { it.openTime }.takeLast(VISIBLE_CANDLE_COUNT)
            }
            val priceRange = remember(orderedCandles) {
                val low = orderedCandles.minOf { it.low }.toDouble()
                val high = orderedCandles.maxOf { it.high }.toDouble()
                val padding = ((high - low) * 0.12).coerceAtLeast(1.0)
                CartesianLayerRangeProvider.fixed(
                    minY = low - padding,
                    maxY = high + padding
                )
            }

            LaunchedEffect(orderedCandles) {
                modelProducer.runTransaction {
                    candlestickModel(
                        x = orderedCandles.map { it.openTime / HOUR_MS },
                        opening = orderedCandles.map { it.open.toDouble() },
                        closing = orderedCandles.map { it.close.toDouble() },
                        low = orderedCandles.map { it.low.toDouble() },
                        high = orderedCandles.map { it.high.toDouble() }
                    )
                }
            }

            val rising = CandlestickCartesianLayer.Candle(
                body = rememberLineComponent(
                    fill = Fill(colors.primary),
                    thickness = 8.dp
                )
            )

            val falling = CandlestickCartesianLayer.Candle(
                body = rememberLineComponent(
                    fill = Fill(colors.error),
                    thickness = 8.dp
                )
            )

            val axisLabel = rememberAxisLabelComponent(
                style = TextStyle(
                    color = colors.onSurfaceVariant,
                    fontSize = 10.sp
                )
            )

            val timeFormatter = remember(currentFilter) {
                CartesianValueFormatter { _, value, _ ->
                    val pattern = if (currentFilter == HistoryTime.ONE_DAY) "MMM d" else "HH:mm"
                    SimpleDateFormat(pattern, Locale.getDefault())
                        .format(Date(value.toLong() * HOUR_MS))
                }
            }

            CartesianChartHost(
                modifier = modifier
                    .fillMaxWidth()
                    .height(260.dp),
                chart = rememberCartesianChart(
                    rememberCandlestickCartesianLayer(
                        candleProvider = CandlestickCartesianLayer.CandleProvider.absolute(
                            bullish = rising,
                            neutral = rising,
                            bearish = falling
                        ),
                        candleSpacing = 4.dp,
                        rangeProvider = priceRange
                    ),
                    endAxis = VerticalAxis.rememberEnd(
                        line = null,
                        tick = null,
                        label = axisLabel,
                        guideline = rememberAxisGuidelineComponent(fill = Fill(colors.outlineVariant)),
                        valueFormatter = remember {
                            CartesianValueFormatter.decimal(
                                decimalCount = 2,
                                thousandsSeparator = ",",
                                prefix = "$"
                            )
                        }
                    ),
                    bottomAxis = HorizontalAxis.rememberBottom(
                        line = null,
                        tick = null,
                        guideline = null,
                        label = axisLabel,
                        valueFormatter = timeFormatter
                    )
                ),
                modelProducer = modelProducer
            )
        } else {
            PriceChartShimmer()
        }
    }
}