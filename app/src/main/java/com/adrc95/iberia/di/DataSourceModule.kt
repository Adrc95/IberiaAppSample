package com.adrc95.iberia.di

import com.adrc95.iberia.data.datasource.AirportRemoteDataSource
import com.adrc95.iberia.data.datasource.FlightDetailRemoteDataSource
import com.adrc95.iberia.data.datasource.FlightRemoteDataSource
import com.adrc95.iberia.data.datasource.LastSearchDataSource
import com.adrc95.iberia.data.datasource.LocationDataSource
import com.adrc95.iberia.data.datasource.RecentFlightLocalDataSource
import com.adrc95.iberia.data.datasource.ThemeDataSource
import com.adrc95.iberia.framework.database.datasource.RecentFlightLocalDataSourceImpl
import com.adrc95.iberia.framework.datastore.datasource.LastSearchPreferencesDataSource
import com.adrc95.iberia.framework.datastore.datasource.ThemePreferencesDataSource
import com.adrc95.iberia.framework.location.datasource.LocationDataSourceImpl
import com.adrc95.iberia.framework.network.datasource.AirportRemoteDataSourceImpl
import com.adrc95.iberia.framework.network.datasource.FlightDetailRemoteDataSourceImpl
import com.adrc95.iberia.framework.network.datasource.FlightRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {
    @Binds
    @Singleton
    abstract fun bindAirportRemoteDataSource(implementation: AirportRemoteDataSourceImpl): AirportRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindFlightDetailRemoteDataSource(implementation: FlightDetailRemoteDataSourceImpl): FlightDetailRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindFlightRemoteDataSource(implementation: FlightRemoteDataSourceImpl): FlightRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindLocationDataSource(implementation: LocationDataSourceImpl): LocationDataSource

    @Binds
    @Singleton
    abstract fun bindLastSearchDataSource(implementation: LastSearchPreferencesDataSource): LastSearchDataSource

    @Binds
    @Singleton
    abstract fun bindThemeDataSource(implementation: ThemePreferencesDataSource): ThemeDataSource

    @Binds
    @Singleton
    abstract fun bindRecentFlightLocalDataSource(implementation: RecentFlightLocalDataSourceImpl): RecentFlightLocalDataSource
}
