package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.framework.network.builder.airportDetailDto
import com.adrc95.iberia.framework.network.builder.flightDetailDto
import com.adrc95.iberia.framework.network.builder.flightDetailLegDto
import com.adrc95.iberia.framework.network.builder.timeDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FlightDetailMapperTest {
    @Test
    fun `given a complete detail when mapping then maps every field`() {
        // When
        val result = flightDetailDto().toDomain()

        // Then
        assertEquals("IB 3137", result?.number)
        assertEquals("Iberia", result?.airline)
        assertEquals("EC-MXY", result?.registration)
        assertEquals("345678", result?.modeS)
        assertEquals("https://example.com/plane.jpg", result?.photoUrl)
        assertEquals("Autor", result?.photoAuthor)
        assertEquals(431, result?.distanceKm)
        assertEquals(233, result?.distanceNm)
        assertEquals(FlightStatus.Scheduled, result?.status)
        assertEquals("11:00", result?.departure?.scheduled)
        assertEquals("Madrid", result?.departure?.city)
        assertEquals(40.4722, result?.departure?.latitude)
    }

    @Test
    fun `given a missing leg when mapping then returns null`() {
        // Then
        assertNull(flightDetailDto { withDeparture(null) }.toDomain())
        assertNull(flightDetailDto { withArrival(null) }.toDomain())
    }

    @Test
    fun `given an airport short name with a dash when mapping then trims it`() {
        // Given
        val dto = flightDetailDto {
            withDeparture(
                flightDetailLegDto { withAirport(airportDetailDto { withShortName("-Agoncillo") }) },
            )
        }

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("Agoncillo", result?.departure?.airportName)
    }

    @Test
    fun `given a revised time when mapping then maps both times`() {
        // Given
        val time = timeDto {
            withUtc("2026-12-03 10:30Z")
            withLocal("2026-12-03 10:30Z")
        }
        val dto = flightDetailDto {
            withDeparture(
                flightDetailLegDto {
                    withScheduledTime(time)
                    withRevisedTime(time)
                },
            )
        }

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("10:30", result?.departure?.scheduled)
        assertEquals("10:30", result?.departure?.revised)
    }

    @Test
    fun `given a cancelled status when mapping then maps it`() {
        // Then
        assertEquals(FlightStatus.Cancelled, flightDetailDto { withStatus("Cancelled") }.toDomain()?.status)
        assertEquals(FlightStatus.Unknown, flightDetailDto { withStatus("Whatever") }.toDomain()?.status)
    }
}
