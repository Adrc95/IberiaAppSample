package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.FakeLocationDataSource
import com.adrc95.iberia.domain.model.Location
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.testing.FixedClock
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LocationRepositoryTest {
    @Test
    fun `when the position is fresh then reuses the cache`() = runTest {
        // Given
        val location = Location(latitude = 42.4606, longitude = -2.3201)
        val dataSource = FakeLocationDataSource(result = LocationResult.Available(location))
        val repository = LocationRepositoryImpl(dataSource, FixedClock())

        // When
        repository.getCurrentLocation()
        val result = repository.getCurrentLocation()

        // Then
        assertEquals(1, dataSource.calls)
        assertEquals(location, (result as LocationResult.Available).location)
    }

    @Test
    fun `when the cache expires then asks for the position again`() = runTest {
        // Given
        val location = Location(latitude = 42.4606, longitude = -2.3201)
        val clock = FixedClock()
        val dataSource = FakeLocationDataSource(result = LocationResult.Available(location))
        val repository = LocationRepositoryImpl(dataSource, clock)

        // When
        repository.getCurrentLocation()
        clock.advanceMinutes(6)
        repository.getCurrentLocation()

        // Then
        assertEquals(2, dataSource.calls)
    }

    @Test
    fun `when the position is unavailable then does not cache it`() = runTest {
        // Given
        val dataSource = FakeLocationDataSource(result = LocationResult.PermissionDenied)
        val repository = LocationRepositoryImpl(dataSource, FixedClock())

        // When
        repository.getCurrentLocation()
        repository.getCurrentLocation()

        // Then
        assertEquals(2, dataSource.calls)
    }
}
