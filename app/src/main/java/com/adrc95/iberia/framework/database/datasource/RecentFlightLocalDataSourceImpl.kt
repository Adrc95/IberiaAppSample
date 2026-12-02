package com.adrc95.iberia.framework.database.datasource

import com.adrc95.iberia.data.DataConstants.MAX_RECENT_FLIGHTS
import com.adrc95.iberia.data.datasource.RecentFlightLocalDataSource
import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.framework.database.dao.RecentFlightDao
import com.adrc95.iberia.framework.database.mapper.toDomain
import com.adrc95.iberia.framework.database.mapper.toEntity
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecentFlightLocalDataSourceImpl @Inject constructor(private val dao: RecentFlightDao) : RecentFlightLocalDataSource {
    override fun observeRecentFlights(): Flow<List<RecentFlight>> =
        dao.observeRecent(MAX_RECENT_FLIGHTS).map { entities -> entities.map { it.toDomain() } }

    override suspend fun saveRecentFlight(flight: RecentFlight) {
        dao.upsert(flight.toEntity())
        dao.trim(MAX_RECENT_FLIGHTS)
    }

    override suspend fun removeRecentFlight(
        number: String,
        date: LocalDate,
    ) {
        dao.delete(number = number, flightDate = date.toString())
    }
}
