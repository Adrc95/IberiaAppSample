package com.adrc95.iberia.data.repository

import app.cash.turbine.test
import com.adrc95.iberia.data.datasource.FakeThemeDataSource
import com.adrc95.iberia.domain.model.ThemeMode
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeRepositoryTest {
    @Test
    fun `when observing then emits the stored theme`() = runTest {
        // Given
        val repository = ThemeRepositoryImpl(FakeThemeDataSource(initial = ThemeMode.DARK))
        // When
        repository.themeMode().test {
            // Then
            assertEquals(ThemeMode.DARK, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when saving then the next read returns that theme`() = runTest {
        // Given
        val repository = ThemeRepositoryImpl(FakeThemeDataSource())
        // When
        repository.setThemeMode(ThemeMode.LIGHT)
        // Then
        repository.themeMode().test {
            assertEquals(ThemeMode.LIGHT, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
