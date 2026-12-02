package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.airport
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.repository.AirportRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SearchAirportsUseCaseTest {
    private val repository: AirportRepository = mockk()
    private val useCase = SearchAirportsUseCase(repository)

    @Test
    fun `when searching by a term then queries the repository with that term`() = runTest {
        // Given
        val airports = listOf(airport())
        coEvery { repository.search("mad") } returns Result.Success(airports)
        // When
        val result = useCase("mad")
        // Then
        assertEquals(Result.Success(airports), result)
        coVerify(exactly = 1) { repository.search("mad") }
    }

    @Test
    fun `when the repository fails then propagates the error`() = runTest {
        // Given
        coEvery { repository.search("mad") } returns Result.Error(AppError.Connectivity)
        // When
        val result = useCase("mad")
        // Then
        assertEquals(Result.Error(AppError.Connectivity), result)
    }
}
