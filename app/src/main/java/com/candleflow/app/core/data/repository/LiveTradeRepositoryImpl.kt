package com.candleflow.app.core.data.repository

import com.candleflow.app.core.domain.models.ConnectionStatus
import com.candleflow.app.core.domain.repository.LiveTradeRepository
import com.candleflow.app.core.domain.models.MarketTicker
import com.candleflow.app.core.domain.models.TradeFeedState
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.wss
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.flow.runningFold
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import java.math.BigDecimal
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.seconds

class LiveTradeRepositoryImpl(
    private val httpClient: HttpClient,
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
) : LiveTradeRepository {

    private val tradeState = openSocket()
        .map<MarketTicker, MarketTicker?> { it }
        .retryWhen { cause, attempt ->
            if (cause is CancellationException || cause !is Exception) {
                return@retryWhen false
            }

            emit(null)
            val duration = if (attempt > 3) 8.seconds else 3.seconds
            delay(duration)
            true
        }
        .runningFold(TradeFeedState()) { previous, ticker ->
            if (ticker == null) {
                previous.copy(connectionStatus = ConnectionStatus.RECONNECTING
                )
            } else {
                TradeFeedState(
                    recentData = ticker,
                    connectionStatus = ConnectionStatus.LIVE
                )
            }
        }
        .stateIn(
            scope = scope,
            started = SharingStarted.Lazily,
            initialValue = TradeFeedState()
        )

    override fun getTradeStream(): StateFlow<TradeFeedState> = tradeState

    private fun openSocket(): Flow<MarketTicker> = flow {
        httpClient.wss(urlString = "wss://stream.binance.com:443/ws/btcusdt@ticker") {
            for (frame in incoming) {
                val text = (frame as? Frame.Text)?.readText() ?: continue
                val json = Json.parseToJsonElement(text).jsonObject

                emit(
                    MarketTicker(
                        price = BigDecimal(json.getValue("c").jsonPrimitive.content),
                        changePercent24h = BigDecimal(json.getValue("P").jsonPrimitive.content),
                        eventTimeMillis = json.getValue("E").jsonPrimitive.long
                    )
                )
            }
        }
    }
}