package com.adrc95.iberia.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.adrc95.iberia.framework.database.IberiaDatabase
import com.adrc95.iberia.framework.database.dao.RecentFlightDao
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [DatabaseModule::class],
)
object DatabaseTestModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): IberiaDatabase = Room
        .inMemoryDatabaseBuilder(context, IberiaDatabase::class.java)
        .setDriver(AndroidSQLiteDriver())
        .build()

    @Provides
    fun provideRecentFlightDao(database: IberiaDatabase): RecentFlightDao = database.recentFlightDao()
}
