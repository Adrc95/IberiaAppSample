package com.adrc95.iberia.domain.usecase

import app.cash.turbine.test
import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.ThemeRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetThemeModeUseCaseTest {
    private val repository: ThemeRepository = mockk()
    private val useCase = GetThemeModeUseCase(repository)

    @Test
    fun `when observing then emits the saved theme`() = runTest {
        // Given
        every { repository.themeMode() } returns flowOf(ThemeMode.DARK)
        // When
        useCase().test {
            // Then
            assertEquals(ThemeMode.DARK, awaitItem())
            awaitComplete()
        }
    }
}
