package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.Location
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.domain.repository.LocationRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetCurrentLocationUseCaseTest {
    private val repository: LocationRepository = mockk()
    private val useCase = GetCurrentLocationUseCase(repository)

    @Test
    fun `when the repository has a position then returns it`() = runTest {
        // Given
        val position = LocationResult.Available(Location(latitude = 42.4606, longitude = -2.3201))
        coEvery { repository.getCurrentLocation() } returns position
        // When
        val result = useCase()
        // Then
        assertEquals(position, result)
        coVerify(exactly = 1) { repository.getCurrentLocation() }
    }

    @Test
    fun `when the permission is denied then propagates it`() = runTest {
        // Given
        coEvery { repository.getCurrentLocation() } returns LocationResult.PermissionDenied
        // When
        val result = useCase()
        // Then
        assertEquals(LocationResult.PermissionDenied, result)
    }
}
