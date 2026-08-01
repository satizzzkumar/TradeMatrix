package com.snv.tradematrix.core.di

import android.content.Context
import androidx.room.Room
import com.snv.tradematrix.core.database.TradeMatrixDatabase
import com.snv.tradematrix.feature_login.data.local.UserSessionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideTradeMatrixDatabase(
        @ApplicationContext context: Context
    ): TradeMatrixDatabase {
        return Room.databaseBuilder(
            context,
            TradeMatrixDatabase::class.java,
            "tradematrix_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideUserSessionDao(
        database: TradeMatrixDatabase
    ): UserSessionDao = database.userSessionDao()
}