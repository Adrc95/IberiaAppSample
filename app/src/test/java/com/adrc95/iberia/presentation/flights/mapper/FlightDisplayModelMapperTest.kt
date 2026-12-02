package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flight
import com.adrc95.iberia.domain.builder.flightLeg
import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FlightDisplayModelMapperTest {
    @Test
    fun `given a flight when mapping then keeps terminal gate and duration`() {
        // Given
        val flight = flight()

        // When
        val result = flight.toDisplayModel()

        // Then
        assertEquals("4", result.departure.terminal)
        assertEquals("J50", result.departure.gate)
        assertEquals(65, result.durationMinutes)
    }

    @Test
    fun `given blank terminal and gate when mapping then maps them as null`() {
        // Given
        val flight = flight {
            withDeparture(
                flightLeg {
                    withTerminal(" ")
                    withGate("")
                },
            )
        }

        // When
        val result = flight.toDisplayModel()

        // Then
        assertNull(result.departure.terminal)
        assertNull(result.departure.gate)
    }

    @Test
    fun `given a delayed status when mapping then maps the display status`() {
        // Given
        val flight = flight { withStatus(FlightStatus.Delayed) }

        // When
        val result = flight.toDisplayModel()

        // Then
        assertEquals(FlightStatusDisplayModel.Delayed, result.status)
    }

    @Test
    fun `when building the date label then contains the day and the separator`() {
        // When
        val label = OUTBOUND.toDateLabel()

        // Then
        assertTrue(label.startsWith("03"))
        assertTrue(label.contains("·"))
    }
}
