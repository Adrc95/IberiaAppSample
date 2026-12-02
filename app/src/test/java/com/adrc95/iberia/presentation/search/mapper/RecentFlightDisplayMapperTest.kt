package com.adrc95.iberia.presentation.search.mapper

import com.adrc95.iberia.domain.builder.recentFlight
import org.junit.Assert.assertEquals
import org.junit.Test

class RecentFlightDisplayMapperTest {
    @Test
    fun `given a recent flight when mapping then builds the route with cities and codes`() {
        // Given
        val flight = recentFlight()

        // When
        val result = flight.toDisplayModel()

        // Then
        assertEquals("Madrid (MAD) → Málaga (AGP)", result.route)
    }

    @Test
    fun `given missing cities when mapping then falls back to the codes`() {
        // Given
        val flight = recentFlight {
            withOriginCity(null)
            withDestinationCity(" ")
        }

        // When
        val result = flight.toDisplayModel()

        // Then
        assertEquals("MAD → AGP", result.route)
    }

    @Test
    fun `given a recent flight when mapping then formats the schedule and shortens the aircraft`() {
        // Given
        val flight = recentFlight { withAircraftModel("Boeing 737-800 (winglets)") }

        // When
        val result = flight.toDisplayModel()

        // Then
        assertEquals("20:40", result.schedule.substringAfter("· ").trim())
        assertEquals("Boeing 737-800", result.aircraftModel)
    }
}
