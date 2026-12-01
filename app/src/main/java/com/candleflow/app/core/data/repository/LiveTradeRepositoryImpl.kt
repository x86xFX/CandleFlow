package com.candleflow.app.core.data.repository

import com.candleflow.app.core.domain.repository.LiveTradeRepository
import com.candleflow.app.feature.market.domain.models.MarketTicker
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.wss
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import java.math.BigDecimal

class LiveTradeRepositoryImpl(
    private val httpClient: HttpClient
) : LiveTradeRepository {
    override fun getTradeStream(): Flow<MarketTicker> = flow {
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