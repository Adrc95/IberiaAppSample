package com.adrc95.iberia.framework.database.mapper

import com.adrc95.iberia.domain.builder.recentFlight
import org.junit.Assert.assertEquals
import org.junit.Test

class RecentFlightMapperTest {
    @Test
    fun `given a recent flight when mapping to entity and back then keeps every field`() {
        // Given
        val flight = recentFlight()
        // When
        val result = flight.toEntity().toDomain()
        // Then
        assertEquals(flight, result)
    }

    @Test
    fun `given a recent flight when mapping to entity then stores the date as iso`() {
        // When
        val entity = recentFlight().toEntity()
        // Then
        assertEquals("2026-12-03", entity.flightDate)
    }
}
