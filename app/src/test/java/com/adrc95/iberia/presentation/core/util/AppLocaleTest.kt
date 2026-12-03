package com.adrc95.iberia.presentation.core.util

import java.util.Locale
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AppLocaleTest {
    private val originalLocale: Locale = Locale.getDefault()

    @Before
    fun `set up`() {
        Locale.setDefault(Locale.forLanguageTag("es-ES"))
    }

    @After
    fun `tear down`() {
        Locale.setDefault(originalLocale)
    }

    @Test
    fun `when the device is spanish then formats with spanish`() {
        // When
        val locale = appLocale
        // Then
        assertEquals("es", locale.language)
    }

    @Test
    fun `when the device is english then formats with english`() {
        // Given
        Locale.setDefault(Locale.US)
        // When
        val locale = appLocale
        // Then
        assertEquals(Locale.ENGLISH, locale)
    }

    @Test
    fun `when the device uses another language then falls back to english`() {
        // Given
        Locale.setDefault(Locale.forLanguageTag("fr-FR"))
        // When
        val locale = appLocale
        // Then
        assertEquals(Locale.ENGLISH, locale)
    }
}
