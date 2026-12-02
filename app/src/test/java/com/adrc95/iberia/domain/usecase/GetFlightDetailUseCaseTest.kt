package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.repository.FlightDetailRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetFlightDetailUseCaseTest {
    private val repository: FlightDetailRepository = mockk()
    private val useCase = GetFlightDetailUseCase(repository)

    @Test
    fun `when the repository succeeds then returns the flight detail`() = runTest {
        // Given
        val flight = flightDetail()
        coEvery { repository.getFlightDetail(flight.number, OUTBOUND, false) } returns Result.Success(flight)

        // When
        val result = useCase(flight.number, OUTBOUND)

        // Then
        assertEquals(Result.Success(flight), result)
    }

    @Test
    fun `when force refresh is requested then calls the repository with force refresh`() = runTest {
        // Given
        val flight = flightDetail()
        coEvery { repository.getFlightDetail(flight.number, OUTBOUND, true) } returns Result.Success(null)

        // When
        useCase(flight.number, OUTBOUND, forceRefresh = true)

        // Then
        coVerify(exactly = 1) { repository.getFlightDetail(flight.number, OUTBOUND, true) }
    }

    @Test
    fun `when the repository fails then propagates the error`() = runTest {
        // Given
        val flight = flightDetail()
        coEvery { repository.getFlightDetail(flight.number, OUTBOUND, false) } returns Result.Error(AppError.Connectivity)

        // When
        val result = useCase(flight.number, OUTBOUND)

        // Then
        assertEquals(Result.Error(AppError.Connectivity), result)
    }
}
