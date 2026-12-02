package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.MALAGA
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flight
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.repository.FlightRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchFlightsUseCaseTest {
    private val repository: FlightRepository = mockk()
    private val useCase = SearchFlightsUseCase(repository)

    @Test
    fun `when the repository succeeds then returns its flights`() = runTest {
        // Given
        val flights = listOf(flight())
        coEvery { repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND) } returns Result.Success(flights)
        // When
        val result = useCase(MADRID.iata, MALAGA.iata, OUTBOUND)
        // Then
        assertEquals(Result.Success(flights), result)
    }

    @Test
    fun `when the repository fails then propagates the error`() = runTest {
        // Given
        coEvery { repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND) } returns Result.Error(AppError.Connectivity)
        // When
        val result = useCase(MADRID.iata, MALAGA.iata, OUTBOUND)
        // Then
        assertEquals(Result.Error(AppError.Connectivity), result)
        coVerify(exactly = 1) { repository.searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND) }
    }
}
