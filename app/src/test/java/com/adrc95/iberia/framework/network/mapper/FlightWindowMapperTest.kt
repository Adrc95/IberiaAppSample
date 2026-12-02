package com.adrc95.iberia.framework.network.mapper

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Test

class FlightWindowMapperTest {
    @Test
    fun `given a day when mapping then returns two twelve hour windows`() {
        // Given
        val date = LocalDate.of(2026, 12, 3)

        // When
        val windows = date.toApiWindows()

        // Then
        assertEquals(2, windows.size)
        assertEquals("2026-12-03T00:00" to "2026-12-03T12:00", windows[0])
    }

    @Test
    fun `given a window ending at midnight when mapping then rolls over to the next day`() {
        // Given
        val date = LocalDate.of(2026, 12, 3)

        // When
        val windows = date.toApiWindows()

        // Then
        assertEquals("2026-12-03T12:00" to "2026-12-04T00:00", windows[1])
    }
}
