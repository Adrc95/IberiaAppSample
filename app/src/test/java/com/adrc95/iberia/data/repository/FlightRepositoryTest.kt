package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.FakeFlightRemoteDataSource
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.MALAGA
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.testing.FixedClock
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FlightRepositoryTest {
    @Test
    fun `when same route and date twice then queries the network once`() = runTest {
        // Given
        val dataSource = FakeFlightRemoteDataSource()
        val repository = FlightRepositoryImpl(dataSource, FixedClock())
        // When
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        // Then
        assertEquals(1, dataSource.calls)
    }

    @Test
    fun `when the route changes then queries the network again`() = runTest {
        // Given
        val dataSource = FakeFlightRemoteDataSource()
        val repository = FlightRepositoryImpl(dataSource, FixedClock())
        // When
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        repository.searchFlights(MALAGA.iata, MADRID.iata, OUTBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the cache expires then queries the network again`() = runTest {
        // Given
        val clock = FixedClock()
        val dataSource = FakeFlightRemoteDataSource()
        val repository = FlightRepositoryImpl(dataSource, clock)
        // When
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        clock.advanceMinutes(3)
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the network fails then returns the error and does not cache it`() = runTest {
        // Given
        val dataSource = FakeFlightRemoteDataSource(error = AppError.Connectivity)
        val repository = FlightRepositoryImpl(dataSource, FixedClock())
        // When
        val first = repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        val second = repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        // Then
        assertTrue(first is Result.Error)
        assertTrue(second is Result.Error)
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the date changes then queries the network again`() = runTest {
        // Given
        val dataSource = FakeFlightRemoteDataSource()
        val repository = FlightRepositoryImpl(dataSource, FixedClock())

        // When
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        repository.searchFlights(MADRID.iata, MALAGA.iata, INBOUND)

        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the result is empty then it is still cached`() = runTest {
        // Given
        val dataSource = FakeFlightRemoteDataSource(flights = emptyList())
        val repository = FlightRepositoryImpl(dataSource, FixedClock())

        // When
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)
        repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND)

        // Then
        assertEquals(1, dataSource.calls)
    }
}
