package com.adrc95.iberia.domain.usecase

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.repository.LastSearchRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetLastSearchUseCaseTest {
    private val repository: LastSearchRepository = mockk()
    private val useCase = GetLastSearchUseCase(repository)

    @Test
    fun `when observing then emits the saved search`() = runTest {
        // Given
        val search = lastSearch()
        every { repository.lastSearch() } returns flowOf(search)
        // When
        useCase().test {
            // Then
            assertEquals(search, awaitItem())
            awaitComplete()
        }
    }
}
