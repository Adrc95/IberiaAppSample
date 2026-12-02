package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flightDetail
import org.junit.Assert.assertEquals
import org.junit.Test

class RecentFlightMapperTest {
    @Test
    fun `given a flight detail when mapping then keeps number route and time`() {
        // Given
        val queriedAt = 1_800_000_000_000
        val detail = flightDetail()
        // When
        val result = detail.toRecentFlight(date = OUTBOUND, queriedAt = queriedAt)
        // Then
        assertEquals(detail.number, result.number)
        assertEquals(OUTBOUND, result.date)
        assertEquals("MAD", result.originIata)
        assertEquals("Madrid", result.originCity)
        assertEquals("AGP", result.destinationIata)
        assertEquals("Málaga", result.destinationCity)
        assertEquals("20:40", result.departureTime)
        assertEquals(queriedAt, result.queriedAt)
    }
}
