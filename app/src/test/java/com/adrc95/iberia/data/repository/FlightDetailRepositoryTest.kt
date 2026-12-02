package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.FakeFlightDetailRemoteDataSource
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.testing.FixedClock
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FlightDetailRepositoryTest {

    @Test
    fun `when the same flight is requested twice then queries the network once`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource()
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        // When
        repository.getFlightDetail(flight.number, OUTBOUND)
        repository.getFlightDetail(flight.number, OUTBOUND)
        // Then
        assertEquals(1, dataSource.calls)
    }

    @Test
    fun `when force refresh then ignores the cache`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource()
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        repository.getFlightDetail(flight.number, OUTBOUND)
        // When
        repository.getFlightDetail(flight.number, OUTBOUND, forceRefresh = true)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the cache expires then queries the network again`() = runTest {
        // Given
        val flight = flightDetail()
        val clock = FixedClock()
        val dataSource = FakeFlightDetailRemoteDataSource()
        val repository = FlightDetailRepositoryImpl(dataSource, clock)
        // When
        repository.getFlightDetail(flight.number, OUTBOUND)
        clock.advanceMinutes(3)
        repository.getFlightDetail(flight.number, OUTBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the flight does not exist then does not cache the empty result`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource(flight = null)
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        // When
        repository.getFlightDetail(flight.number, OUTBOUND)
        repository.getFlightDetail(flight.number, OUTBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the network fails then returns the error and does not cache it`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource(error = AppError.Connectivity)
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        // When
        val result = repository.getFlightDetail(flight.number, OUTBOUND)
        repository.getFlightDetail(flight.number, OUTBOUND)
        // Then
        assertTrue(result is Result.Error)
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the date changes then queries the network again`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource()
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        // When
        repository.getFlightDetail(flight.number, OUTBOUND)
        repository.getFlightDetail(flight.number, INBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when force refresh happens then the cache keeps the fresh value`() = runTest {
        // Given
        val flight = flightDetail()
        val dataSource = FakeFlightDetailRemoteDataSource()
        val repository = FlightDetailRepositoryImpl(dataSource, FixedClock())
        // When
        repository.getFlightDetail(flight.number, OUTBOUND)
        repository.getFlightDetail(flight.number, OUTBOUND, forceRefresh = true)
        repository.getFlightDetail(flight.number, OUTBOUND)
        // Then
        assertEquals(2, dataSource.calls)
    }
}
