package com.adrc95.iberia.presentation.core.util

import java.time.LocalDate
import java.util.Locale
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DateExtensionTest {
    private val originalLocale: Locale = Locale.getDefault()

    @Before
    fun `set up`() {
        Locale.setDefault(Locale("es", "ES"))
    }

    @After
    fun `tear down`() {
        Locale.setDefault(originalLocale)
    }

    @Test
    fun `when formatting the short date then includes the day and the month`() {
        val date: LocalDate = LocalDate.of(2026, 12, 3)
        assertEquals("03 Dic", date.shortDate())
    }

    @Test
    fun `when formatting the long date then includes the day month and weekday`() {
        val date: LocalDate = LocalDate.of(2026, 12, 3)
        assertEquals("03 Diciembre", date.dayMonthLong())
    }

    @Test
    fun `when formatting the weekday then returns the abbreviated name`() {
        val date: LocalDate = LocalDate.of(2026, 12, 3)
        assertEquals("Jue", date.weekdayShort())
        assertEquals("J", date.dayOfWeek.weekdayLetter())
    }

    @Test
    fun `when formatting the full date then includes the weekday and the year`() {
        val date: LocalDate = LocalDate.of(2026, 12, 3)
        assertEquals("Jueves, 2026", date.longDate())
    }
}
