package com.adrc95.iberia.presentation.core.util

import java.time.Instant
import java.util.TimeZone
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TimeExtensionTest {
    private val originalTimeZone: TimeZone = TimeZone.getDefault()

    @Before
    fun `set up`() {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"))
    }

    @After
    fun `tear down`() {
        TimeZone.setDefault(originalTimeZone)
    }

    @Test
    fun `when formatting a timestamp then returns the clock time`() {
        val timestamp = Instant.parse("2026-12-02T10:00:00Z").toEpochMilli()
        val result = timestamp.toClockLabel()
        assertEquals("10:00", result)
    }
}
