package com.adrc95.iberia.di

import com.adrc95.iberia.data.repository.AirportRepositoryImpl
import com.adrc95.iberia.data.repository.FlightDetailRepositoryImpl
import com.adrc95.iberia.data.repository.FlightRepositoryImpl
import com.adrc95.iberia.data.repository.LastSearchRepositoryImpl
import com.adrc95.iberia.data.repository.LocationRepositoryImpl
import com.adrc95.iberia.data.repository.RecentFlightsRepositoryImpl
import com.adrc95.iberia.data.repository.ThemeRepositoryImpl
import com.adrc95.iberia.domain.repository.AirportRepository
import com.adrc95.iberia.domain.repository.FlightDetailRepository
import com.adrc95.iberia.domain.repository.FlightRepository
import com.adrc95.iberia.domain.repository.LastSearchRepository
import com.adrc95.iberia.domain.repository.LocationRepository
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import com.adrc95.iberia.domain.repository.ThemeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAirportRepository(impl: AirportRepositoryImpl): AirportRepository

    @Binds
    @Singleton
    abstract fun bindLocationRepository(impl: LocationRepositoryImpl): LocationRepository

    @Binds
    @Singleton
    abstract fun bindLastSearchRepository(impl: LastSearchRepositoryImpl): LastSearchRepository

    @Binds
    @Singleton
    abstract fun bindFlightRepository(impl: FlightRepositoryImpl): FlightRepository

    @Binds
    @Singleton
    abstract fun bindFlightDetailRepository(impl: FlightDetailRepositoryImpl): FlightDetailRepository

    @Binds
    @Singleton
    abstract fun bindThemeRepository(impl: ThemeRepositoryImpl): ThemeRepository

    @Binds
    @Singleton
    abstract fun bindRecentFlightsRepository(impl: RecentFlightsRepositoryImpl): RecentFlightsRepository
}
