package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.model.RecentFlight
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow

interface RecentFlightsRepository {
    fun observeRecentFlights(): Flow<List<RecentFlight>>

    suspend fun saveRecentFlight(flight: RecentFlight)

    suspend fun removeRecentFlight(
        number: String,
        date: LocalDate,
    )
}
