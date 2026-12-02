package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.ThemeRepository
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class SetThemeModeUseCaseTest {
    private val repository: ThemeRepository = mockk()
    private val useCase = SetThemeModeUseCase(repository)

    @Test
    fun `when dark mode is saved then the repository stores dark mode`() = runTest {
        // Given
        coEvery { repository.setThemeMode(ThemeMode.DARK) } just Runs
        // When
        useCase(ThemeMode.DARK)
        // Then
        coVerify(exactly = 1) { repository.setThemeMode(ThemeMode.DARK) }
    }
}
