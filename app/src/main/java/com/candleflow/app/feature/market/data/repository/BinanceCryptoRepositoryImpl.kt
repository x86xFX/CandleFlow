package com.candleflow.app.feature.market.data.repository

import com.candleflow.app.feature.market.data.mapper.toMarketCandle
import com.candleflow.app.feature.market.data.remote.dto.BinanceKlineDto
import com.candleflow.app.feature.market.domain.models.HistoryTime
import com.candleflow.app.feature.market.domain.models.MarketCandle
import com.candleflow.app.feature.market.domain.repository.BinanceCryptoRepository
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import kotlin.coroutines.cancellation.CancellationException

class BinanceCryptoRepositoryImpl(
    private val client: HttpClient
) : BinanceCryptoRepository {

    override suspend fun getCandles(interval: HistoryTime): Result<List<MarketCandle>> {
        return try {
            val response = client.get(urlString = "https://data-api.binance.vision/api/v3/klines") {
                parameter("symbol", "BTCUSDT")
                parameter("interval", interval.duration)
                parameter("limit", 60)
            }

            val candles = Json.parseToJsonElement(response.bodyAsText()).jsonArray.map { item ->
                val fields = item.jsonArray

                BinanceKlineDto(
                    openTime = fields[0].jsonPrimitive.long,
                    open = fields[1].jsonPrimitive.content,
                    high = fields[2].jsonPrimitive.content,
                    low = fields[3].jsonPrimitive.content,
                    close = fields[4].jsonPrimitive.content,
                    volume = fields[5].jsonPrimitive.content,
                    closeTime = fields[6].jsonPrimitive.long,
                    quoteVolume = fields[7].jsonPrimitive.content,
                    tradeCount = fields[8].jsonPrimitive.long,
                    takerBuyBaseVolume = fields[9].jsonPrimitive.content,
                    takerBuyQuoteVolume = fields[10].jsonPrimitive.content,
                    ignored = fields[11].jsonPrimitive.content
                )
            }

            Result.success(candles.map { it.toMarketCandle() })

        } catch (cancellation: CancellationException) {
            throw cancellation

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
