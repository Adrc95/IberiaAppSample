package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.builder.recentFlight
import com.adrc95.iberia.domain.model.RecentFlight
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeRecentFlightLocalDataSource(initial: List<RecentFlight> = listOf(recentFlight())) : RecentFlightLocalDataSource {
    private val state = MutableStateFlow(initial)

    override fun observeRecentFlights(): Flow<List<RecentFlight>> = state

    override suspend fun saveRecentFlight(flight: RecentFlight) {
        state.value += flight
    }

    override suspend fun removeRecentFlight(
        number: String,
        date: LocalDate,
    ) {
        state.value = state.value.filterNot { it.number == number && it.date == date }
    }
}
