package com.adrc95.iberia.domain.usecase

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.recentFlight
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class RecentFlightsUseCaseTest {
    private val repository: RecentFlightsRepository = mockk()
    private val observe = ObserveRecentFlightsUseCase(repository)
    private val save = SaveRecentFlightUseCase(repository)
    private val remove = RemoveRecentFlightUseCase(repository)

    @Test
    fun `when observing then emits the repository flights`() = runTest {
        // Given
        val flights = listOf(recentFlight())
        every { repository.observeRecentFlights() } returns flowOf(flights)

        // When
        observe().test {
            // Then
            assertEquals(flights, awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `when a recent flight is saved then the repository stores that flight`() = runTest {
        // Given
        val flight = recentFlight()
        coEvery { repository.saveRecentFlight(flight) } just Runs

        // When
        save(flight)

        // Then
        coVerify(exactly = 1) { repository.saveRecentFlight(flight) }
    }

    @Test
    fun `when a recent flight is removed then the repository deletes its number and date`() = runTest {
        // Given
        val flight = recentFlight()
        coEvery { repository.removeRecentFlight(flight.number, flight.date) } just Runs

        // When
        remove(flight.number, flight.date)

        // Then
        coVerify(exactly = 1) { repository.removeRecentFlight(flight.number, flight.date) }
    }
}
