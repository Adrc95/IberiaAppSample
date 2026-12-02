package com.adrc95.iberia.data.repository

import app.cash.turbine.test
import com.adrc95.iberia.data.datasource.FakeRecentFlightLocalDataSource
import com.adrc95.iberia.domain.builder.recentFlight
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RecentFlightsRepositoryTest {
    @Test
    fun `when observing then emits the stored flights`() = runTest {
        // Given
        val flight = recentFlight()
        val repository = RecentFlightsRepositoryImpl(FakeRecentFlightLocalDataSource(initial = listOf(flight)))
        // When
        repository.observeRecentFlights().test {
            // Then
            assertEquals(listOf(flight), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when saving then the next read includes that flight`() = runTest {
        // Given
        val repository = RecentFlightsRepositoryImpl(FakeRecentFlightLocalDataSource(initial = emptyList()))
        val flight = recentFlight()
        // When
        repository.saveRecentFlight(flight)
        // Then
        repository.observeRecentFlights().test {
            assertEquals(listOf(flight), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when removing then the next read does not include it`() = runTest {
        // Given
        val flight = recentFlight()
        val repository = RecentFlightsRepositoryImpl(FakeRecentFlightLocalDataSource(initial = listOf(flight)))
        // When
        repository.removeRecentFlight(flight.number, flight.date)
        // Then
        repository.observeRecentFlights().test {
            assertTrue(awaitItem().isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
