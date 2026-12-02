package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.builder.flightDetailLeg
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FlightDetailDisplayMapperTest {
    @Test
    fun `given a model with a parenthetical when mapping then shortens it`() {
        // Given
        val detail = flightDetail { withAircraftModel("Boeing 737-800 (winglets)") }
        // When
        val result = detail.toDisplayModel()
        // Then
        assertEquals("Boeing 737-800", result.aircraftModel)
        assertEquals("EC-MXY • Boeing 737-800", result.aircraftLine)
    }

    @Test
    fun `given a revised time equal to the scheduled when mapping then hides it`() {
        // Given
        val leg = flightDetailLeg {
            withScheduled("20:40")
            withRevised("20:40")
        }
        // When
        val result = flightDetail { withDeparture(leg) }.toDisplayModel()
        // Then
        assertNull(result.departure.revisedTime)
    }

    @Test
    fun `given a blank photo author when mapping then maps it as null`() {
        // When
        val result = flightDetail { withPhotoAuthor(" ") }.toDisplayModel()
        // Then
        assertNull(result.photoAuthor)
    }

    @Test
    fun `given a detail when mapping then keeps the codeshare status and the distance`() {
        // When
        val result = flightDetail().toDisplayModel()
        // Then
        assertEquals("IsOperator", result.codeshareStatus)
        assertEquals(431, result.distanceKm)
        assertEquals(233, result.distanceNm)
        assertEquals("Mostrador 210", result.checkInDesk)
    }

    @Test
    fun `given a blank check in desk when mapping then maps an empty string`() {
        // Given
        val leg = flightDetailLeg { withCheckInDesk(null) }
        // When
        val result = flightDetail { withDeparture(leg) }.toDisplayModel()
        // Then
        assertEquals("", result.checkInDesk)
    }
}
