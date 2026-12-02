package com.adrc95.iberia.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.adrc95.iberia.framework.database.DatabaseConstants.DATABASE_NAME
import com.adrc95.iberia.framework.database.IberiaDatabase
import com.adrc95.iberia.framework.database.dao.RecentFlightDao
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
    fun provideDatabase(@ApplicationContext context: Context): IberiaDatabase = Room
        .databaseBuilder(context, IberiaDatabase::class.java, DATABASE_NAME)
        .setDriver(AndroidSQLiteDriver())
        .build()

    @Provides
    fun provideRecentFlightDao(database: IberiaDatabase): RecentFlightDao = database.recentFlightDao()
}
