package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.repository.LastSearchRepository
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class SaveLastSearchUseCaseTest {
    private val repository: LastSearchRepository = mockk()
    private val useCase = SaveLastSearchUseCase(repository)

    @Test
    fun `when a search is saved then the repository receives the whole search`() = runTest {
        // Given
        val search = lastSearch()
        coEvery { repository.save(search) } just Runs
        // When
        useCase(search)
        // Then
        coVerify(exactly = 1) { repository.save(search) }
    }
}
