package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.model.TripDates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SelectTripDateUseCaseTest {
    private val useCase = SelectTripDateUseCase()

    @Test
    fun `when one way then replaces the start date without end`() {
        // When
        val result = useCase(
            current = TripDates(start = OUTBOUND, end = INBOUND),
            date = OUTBOUND,
            isRoundTrip = false,
        )
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when there is no start date then starts a new range`() {
        // When
        val result = useCase(TripDates(), OUTBOUND, isRoundTrip = true)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when the range is complete then restarts from the clicked day`() {
        // When
        val result = useCase(TripDates(start = OUTBOUND, end = INBOUND), OUTBOUND, isRoundTrip = true)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when the day is before the start then moves the start`() {
        // When
        val result = useCase(TripDates(start = INBOUND), OUTBOUND, isRoundTrip = true)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when the day is after the start then sets the end`() {
        // When
        val result = useCase(TripDates(start = OUTBOUND), INBOUND, isRoundTrip = true)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertEquals(INBOUND, result.end)
    }
}
