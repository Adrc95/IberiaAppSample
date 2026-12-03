package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.model.TripDates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ResolveTripDatesUseCaseTest {
    private val useCase = ResolveTripDatesUseCase()

    @Test
    fun `when the user picked dates then uses them`() {
        // Given
        val picked = TripDates(start = OUTBOUND, end = INBOUND)
        // When
        val result = useCase(lastSearch(), picked)
        // Then
        assertEquals(picked, result)
    }

    @Test
    fun `when the search has dates then uses the saved ones`() {
        // When
        val result = useCase(lastSearch(), picked = null)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertEquals(INBOUND, result.end)
    }

    @Test
    fun `when round trip without return date then leaves the end empty`() {
        // Given
        val search = lastSearch { withInboundDate(null) }
        // When
        val result = useCase(search, picked = null)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when one way without return date then leaves the end empty`() {
        // Given
        val search = lastSearch {
            withInboundDate(null)
            withIsRoundTrip(false)
        }
        // When
        val result = useCase(search, picked = null)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when one way with a stored return date then ignores it`() {
        // Given
        val search = lastSearch { withIsRoundTrip(false) }
        // When
        val result = useCase(search, picked = null)
        // Then
        assertEquals(OUTBOUND, result.start)
        assertNull(result.end)
    }

    @Test
    fun `when there is no outbound date then returns empty dates`() {
        // Given
        val search = lastSearch {
            withOutboundDate(null)
            withInboundDate(null)
        }
        // When
        val result = useCase(search, picked = null)
        // Then
        assertNull(result.start)
        assertNull(result.end)
    }
}
