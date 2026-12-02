package com.adrc95.iberia.presentation.settings.mapper

import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeModeMapperTest {
    @Test
    fun `given a domain theme mode when mapping then returns the display mode`() {
        // Then
        assertEquals(ThemeModeDisplayModel.System, ThemeMode.SYSTEM.toDisplayModel())
        assertEquals(ThemeModeDisplayModel.Light, ThemeMode.LIGHT.toDisplayModel())
        assertEquals(ThemeModeDisplayModel.Dark, ThemeMode.DARK.toDisplayModel())
    }

    @Test
    fun `given a display theme mode when mapping then returns the domain mode`() {
        // Then
        assertEquals(ThemeMode.SYSTEM, ThemeModeDisplayModel.System.toDomain())
        assertEquals(ThemeMode.LIGHT, ThemeModeDisplayModel.Light.toDomain())
        assertEquals(ThemeMode.DARK, ThemeModeDisplayModel.Dark.toDomain())
    }
}
