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

class SearchAirportsByLocationUseCaseTest {
    private val repository: AirportRepository = mockk()
    private val useCase = SearchAirportsByLocationUseCase(repository)

    @Test
    fun `when the repository fails then propagates the error`() = runTest {
        // Given
        val latitude = 42.4606
        val longitude = -2.3201
        coEvery { repository.searchByLocation(latitude, longitude) } returns Result.Error(AppError.Connectivity)
        // When
        val result = useCase(latitude, longitude)
        // Then
        assertEquals(Result.Error(AppError.Connectivity), result)
    }

    @Test
    fun `when searching by location then queries the repository with those coordinates`() = runTest {
        // Given
        val logrono = airport {
            withIata("RJL")
            withIcao("LERJ")
            withName("Agoncillo")
            withCity("Logroño")
        }
        val latitude = 42.4606
        val longitude = -2.3201
        coEvery { repository.searchByLocation(latitude, longitude) } returns Result.Success(listOf(logrono))
        // When
        val result = useCase(latitude, longitude)
        // Then
        assertEquals(Result.Success(listOf(logrono)), result)
        coVerify(exactly = 1) { repository.searchByLocation(latitude, longitude) }
    }
}
