package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.framework.network.builder.airportRefDto
import com.adrc95.iberia.framework.network.builder.flightDto
import com.adrc95.iberia.framework.network.builder.flightLegDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FlightMapperTest {
    @Test
    fun `given a complete flight when mapping then maps it`() {
        // Given
        val origin = "MAD"

        // When
        val result = flightDto().toDomainOrNull(origin)

        // Then
        assertEquals("IB 3137", result?.number)
        assertEquals("Iberia", result?.airline)
        assertEquals("Airbus A320", result?.aircraft)
        assertEquals(FlightStatus.Scheduled, result?.status)
        assertEquals(75, result?.durationMinutes)
        assertEquals("AGP", result?.arrival?.airportIata)
        assertEquals("12:15", result?.arrival?.time)
        assertEquals("4", result?.departure?.terminal)
    }

    @Test
    fun `given a departure without airport when mapping then uses the searched origin`() {
        // Given
        val origin = "MAD"

        // When
        val result = flightDto().toDomainOrNull(origin)

        // Then
        assertEquals(origin, result?.departure?.airportIata)
    }

    @Test
    fun `given a missing departure leg when mapping then returns null`() {
        // Given
        val origin = "MAD"
        val dto = flightDto { withDeparture(null) }

        // When
        val result = dto.toDomainOrNull(origin)

        // Then
        assertNull(result)
    }

    @Test
    fun `given missing times when mapping then the duration is null`() {
        // Given
        val origin = "MAD"
        val dto = flightDto {
            withDeparture(flightLegDto { withScheduledTime(null) })
        }

        // When
        val result = dto.toDomainOrNull(origin)

        // Then
        assertNull(result?.durationMinutes)
    }

    @Test
    fun `given a missing arrival airport when mapping then returns null`() {
        // Given
        val origin = "MAD"
        val dto = flightDto { withArrival(flightLegDto { withAirport(null) }) }

        // When
        val result = dto.toDomainOrNull(origin)

        // Then
        assertNull(result)
    }

    @Test
    fun `given a blank arrival iata when mapping then returns null`() {
        // Given
        val origin = "MAD"
        val dto = flightDto {
            withArrival(flightLegDto { withAirport(airportRefDto { withIata(" ") }) })
        }

        // When
        val result = dto.toDomainOrNull(origin)

        // Then
        assertNull(result)
    }

    @Test
    fun `given a known status when mapping then maps it`() {
        // Then
        assertEquals(FlightStatus.Scheduled, statusOf("Expected"))
        assertEquals(FlightStatus.Departed, statusOf("Departed"))
        assertEquals(FlightStatus.Arrived, statusOf("Arrived"))
        assertEquals(FlightStatus.Delayed, statusOf("Delayed"))
        assertEquals(FlightStatus.Cancelled, statusOf("Cancelled"))
        assertEquals(FlightStatus.Diverted, statusOf("Diverted"))
        assertEquals(FlightStatus.Unknown, statusOf("Whatever"))
    }

    private fun statusOf(status: String): FlightStatus? {
        val dto = flightDto { withStatus(status) }

        return dto.toDomainOrNull("MAD")?.status
    }
}
