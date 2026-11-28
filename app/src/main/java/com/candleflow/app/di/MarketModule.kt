package com.candleflow.app.di

import com.candleflow.app.feature.market.data.remote.BinanceCryptoRepositoryImpl
import com.candleflow.app.feature.market.domain.repository.BinanceCryptoRepository
import com.candleflow.app.feature.market.domain.usecases.GetCandlesUseCase
import com.candleflow.app.feature.market.domain.usecases.GetLiveTradePriceUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.websocket.WebSockets
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MarketModule {

    @Provides
    @Singleton
    fun provideKtorClient(): HttpClient {
        return HttpClient(OkHttp) {
            expectSuccess = true
            install(HttpTimeout) {
                requestTimeoutMillis = 15_000
                connectTimeoutMillis = 10_000
            }

            install(ContentNegotiation) {
                json(
                    json = Json {
                        isLenient = true
                        ignoreUnknownKeys = true
                        prettyPrint = true
                    }
                )
            }

            install(Logging) {
                logger = Logger.ANDROID
            }

            install(WebSockets)
        }
    }

    @Provides
    fun provideCandleRepository(client: HttpClient): BinanceCryptoRepository {
        return BinanceCryptoRepositoryImpl(client)
    }

    @Provides
    fun provideGetCandleUseCase(repository: BinanceCryptoRepository): GetCandlesUseCase {
        return GetCandlesUseCase(repository)
    }

    @Provides
    fun provideGetLiveTradePriceUseCase(repository: BinanceCryptoRepository): GetLiveTradePriceUseCase {
        return GetLiveTradePriceUseCase(repository)
    }
}