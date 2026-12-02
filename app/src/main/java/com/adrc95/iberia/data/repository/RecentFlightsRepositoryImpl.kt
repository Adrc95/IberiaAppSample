package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.RecentFlightLocalDataSource
import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class RecentFlightsRepositoryImpl @Inject constructor(private val dataSource: RecentFlightLocalDataSource) : RecentFlightsRepository {
    override fun observeRecentFlights(): Flow<List<RecentFlight>> = dataSource.observeRecentFlights()

    override suspend fun saveRecentFlight(flight: RecentFlight) = dataSource.saveRecentFlight(flight)

    override suspend fun removeRecentFlight(
        number: String,
        date: LocalDate,
    ) = dataSource.removeRecentFlight(number, date)
}
