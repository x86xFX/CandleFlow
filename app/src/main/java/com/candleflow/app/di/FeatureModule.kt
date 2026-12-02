package com.candleflow.app.di

import com.candleflow.app.core.data.local.CandleFlowDatabase
import com.candleflow.app.core.data.local.dao.MarketAndTradeDao
import com.candleflow.app.feature.market.data.repository.RemoteCandleRepositoryImpl
import com.candleflow.app.core.data.repository.CandleFlowLocalRepositoryImpl
import com.candleflow.app.core.data.repository.LiveTradeRepositoryImpl
import com.candleflow.app.feature.market.domain.repository.RemoteCandleRepository
import com.candleflow.app.core.domain.repository.CandleFlowLocalRepository
import com.candleflow.app.core.domain.repository.LiveTradeRepository
import com.candleflow.app.feature.market.domain.usecases.GetCandlesUseCase
import com.candleflow.app.feature.market.domain.usecases.CompleteTransactionUseCase
import com.candleflow.app.core.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.core.domain.usecases.GetWalletUseCase
import com.candleflow.app.feature.activity.domain.usecases.GetTradesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FeatureModule {

    @Provides
    fun provideMarketDao(db: CandleFlowDatabase): MarketAndTradeDao {
        return db.marketDao()
    }

    @Provides
    fun provideCandleRepository(client: HttpClient): RemoteCandleRepository {
        return RemoteCandleRepositoryImpl(client)
    }

    @Provides
    fun provideCandleFlowLocalRepository(database: CandleFlowDatabase): CandleFlowLocalRepository {
        return CandleFlowLocalRepositoryImpl(database)
    }

    @Provides
    @Singleton
    fun provideLiveTradeRepository(client: HttpClient): LiveTradeRepository {
        return LiveTradeRepositoryImpl(client)
    }

    @Provides
    fun provideGetCandleUseCase(repository: RemoteCandleRepository): GetCandlesUseCase {
        return GetCandlesUseCase(repository)
    }

    @Provides
    fun provideGetLiveTradePriceUseCase(repository: LiveTradeRepository): GetLiveTradePriceUseCase {
        return GetLiveTradePriceUseCase(repository)
    }

    @Provides
    fun provideGetWalletUseCase(repository: CandleFlowLocalRepository): GetWalletUseCase {
        return GetWalletUseCase(repository)
    }

    @Provides
    fun provideCompleteTransactionUseCase(repository: CandleFlowLocalRepository): CompleteTransactionUseCase {
        return CompleteTransactionUseCase(repository)
    }

    @Provides
    fun provideGetTradesUseCase(repository: CandleFlowLocalRepository): GetTradesUseCase {
        return GetTradesUseCase(repository)
    }
}