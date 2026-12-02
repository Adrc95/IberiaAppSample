package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.model.RecentFlight
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeRecentFlightsRepository : RecentFlightsRepository {
    val flights = MutableStateFlow<List<RecentFlight>>(emptyList())

    override fun observeRecentFlights(): Flow<List<RecentFlight>> = flights

    override suspend fun saveRecentFlight(flight: RecentFlight) {
        flights.value = flights.value.filterNot { it.number == flight.number && it.date == flight.date } + flight
    }

    override suspend fun removeRecentFlight(
        number: String,
        date: LocalDate,
    ) {
        flights.value = flights.value.filterNot { it.number == number && it.date == date }
    }
}
