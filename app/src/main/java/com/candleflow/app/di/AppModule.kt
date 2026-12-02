package com.candleflow.app.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.candleflow.app.core.data.local.CandleFlowDatabase
import com.candleflow.app.core.data.network.KtorClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideKtorClient(): HttpClient {
        return KtorClient().create()
    }

    @Provides
    @Singleton
    fun provideCandleFlowDatabase(@ApplicationContext context: Context): CandleFlowDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = CandleFlowDatabase::class.java,
            name = "candleflow.db"
        ).addCallback(
            callback = object : RoomDatabase.Callback() {
                override fun onOpen(db: SupportSQLiteDatabase) {
                    super.onOpen(db)
                    db.execSQL(
                        """
                        INSERT OR IGNORE INTO wallet (id, usdBalance, btcBalance)
                        VALUES (1, '10000.00', '0.00000000')
                        """.trimIndent()
                    )
                }
            }
        ).build()
    }
}