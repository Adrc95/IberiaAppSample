package com.adrc95.iberia.presentation.settings

import app.cash.turbine.test
import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.usecase.GetThemeModeUseCase
import com.adrc95.iberia.domain.usecase.SetThemeModeUseCase
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel
import io.mockk.MockKAnnotations
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.just
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var getThemeMode: GetThemeModeUseCase

    @MockK
    private lateinit var setThemeMode: SetThemeModeUseCase

    private fun createViewModel() = SettingsViewModel(
        getThemeMode = getThemeMode,
        setThemeMode = setThemeMode,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
        coEvery { setThemeMode(any()) } just Runs
    }

    @Test
    fun `given dark theme when observing then emits dark`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getThemeMode() } returns flowOf(ThemeMode.DARK)
        // When
        val viewModel = createViewModel()
        viewModel.themeMode.test {
            // Then
            assertEquals(ThemeModeDisplayModel.Dark, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given light selected when selecting then saves light`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getThemeMode() } returns flowOf(ThemeMode.SYSTEM)
        val viewModel = createViewModel()
        // When
        viewModel.onThemeModeSelected(ThemeModeDisplayModel.Light)
        advanceUntilIdle()
        // Then
        coVerify { setThemeMode(ThemeMode.LIGHT) }
    }
}
