package com.candleflow.app.di

import com.candleflow.app.core.data.CandleFlowDatabase
import com.candleflow.app.feature.market.data.local.dao.MarketDao
import com.candleflow.app.feature.market.data.repository.BinanceCryptoRepositoryImpl
import com.candleflow.app.feature.market.data.repository.CandleFlowLocalRepositoryImpl
import com.candleflow.app.feature.market.domain.repository.BinanceCryptoRepository
import com.candleflow.app.feature.market.domain.repository.CandleFlowLocalRepository
import com.candleflow.app.feature.market.domain.usecases.GetCandlesUseCase
import com.candleflow.app.feature.market.domain.usecases.CompleteTransactionUseCase
import com.candleflow.app.feature.market.domain.usecases.GetLiveTradePriceUseCase
import com.candleflow.app.feature.market.domain.usecases.GetWalletUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient

@Module
@InstallIn(SingletonComponent::class)
object MarketModule {

    @Provides
    fun provideMarketDao(db: CandleFlowDatabase): MarketDao {
        return db.marketDao()
    }

    @Provides
    fun provideCandleRepository(client: HttpClient): BinanceCryptoRepository {
        return BinanceCryptoRepositoryImpl(client)
    }

    @Provides
    fun provideCandleFlowLocalRepository(database: CandleFlowDatabase): CandleFlowLocalRepository {
        return CandleFlowLocalRepositoryImpl(database)
    }

    @Provides
    fun provideGetCandleUseCase(repository: BinanceCryptoRepository): GetCandlesUseCase {
        return GetCandlesUseCase(repository)
    }

    @Provides
    fun provideGetLiveTradePriceUseCase(repository: BinanceCryptoRepository): GetLiveTradePriceUseCase {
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
}