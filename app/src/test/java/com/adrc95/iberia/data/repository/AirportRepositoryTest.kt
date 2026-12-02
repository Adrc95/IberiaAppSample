package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.datasource.FakeAirportRemoteDataSource
import com.adrc95.iberia.domain.builder.airport
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.testing.FixedClock
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AirportRepositoryTest {
    @Test
    fun `when same query twice then hits the network once`() = runTest {
        // Given
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())
        // When
        repository.search("mad")
        repository.search("mad")
        // Then
        assertEquals(1, dataSource.calls)
    }

    @Test
    fun `when query has different case then uses the same cache entry`() = runTest {
        // Given
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())
        // When
        repository.search("  MAD ")
        repository.search("mad")
        // Then
        assertEquals(1, dataSource.calls)
    }

    @Test
    fun `when cache expired then queries the network again`() = runTest {
        // Given
        val clock = FixedClock()
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, clock)
        // When
        repository.search("mad")
        clock.advanceMinutes(6)
        repository.search("mad")
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the source fails then does not cache the error`() = runTest {
        // Given
        val dataSource = FakeAirportRemoteDataSource(error = AppError.Connectivity)
        val repository = AirportRepositoryImpl(dataSource, FixedClock())
        // When
        repository.search("mad")
        repository.search("mad")
        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when query succeeds then returns the airports`() = runTest {
        // Given
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())
        // When
        val result = repository.search("mad")
        // Then
        assertEquals(Result.Success(listOf(airport())), result)
    }

    @Test
    fun `when checking the airport cache ttl then it is between two and five minutes`() {
        // When
        val minutes = DataConstants.AIRPORT_CACHE_TTL.toMinutes()
        // Then
        assertTrue(
            "TTL fuera del rango pedido: $minutes minutos",
            minutes in 2..5,
        )
    }

    @Test
    fun `when nearby airports are requested twice then hits the network once`() = runTest {
        // Given
        val latitude = 42.4606
        val longitude = -2.3201
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())

        // When
        repository.searchByLocation(latitude, longitude)
        repository.searchByLocation(latitude, longitude)

        // Then
        assertEquals(1, dataSource.locationCalls)
    }

    @Test
    fun `when the coordinates are in the same grid then uses the same cache`() = runTest {
        // Given
        val latitude = 42.4606
        val longitude = -2.3201
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())

        // When
        repository.searchByLocation(latitude, longitude)
        repository.searchByLocation(latitude + 0.0005, longitude + 0.0005)

        // Then
        assertEquals(1, dataSource.locationCalls)
    }

    @Test
    fun `when the location cache expires then queries the network again`() = runTest {
        // Given
        val latitude = 42.4606
        val longitude = -2.3201
        val clock = FixedClock()
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, clock)

        // When
        repository.searchByLocation(latitude, longitude)
        clock.advanceMinutes(6)
        repository.searchByLocation(latitude, longitude)

        // Then
        assertEquals(2, dataSource.locationCalls)
    }

    @Test
    fun `when the location source fails then does not cache the error`() = runTest {
        // Given
        val latitude = 42.4606
        val longitude = -2.3201
        val dataSource = FakeAirportRemoteDataSource(error = AppError.Connectivity)
        val repository = AirportRepositoryImpl(dataSource, FixedClock())

        // When
        repository.searchByLocation(latitude, longitude)
        repository.searchByLocation(latitude, longitude)

        // Then
        assertEquals(2, dataSource.locationCalls)
    }

    @Test
    fun `when the term is blank then returns empty without querying the network`() = runTest {
        // Given
        val dataSource = FakeAirportRemoteDataSource()
        val repository = AirportRepositoryImpl(dataSource, FixedClock())

        // When
        val result = repository.search("   ")

        // Then
        assertEquals(Result.Success(emptyList<Airport>()), result)
        assertEquals(0, dataSource.calls)
    }
}
