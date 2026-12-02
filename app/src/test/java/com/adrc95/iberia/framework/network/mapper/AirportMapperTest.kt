package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.framework.network.builder.airportDto
import org.junit.Assert.assertEquals
import org.junit.Test

class AirportMapperTest {
    @Test
    fun `given a complete dto when mapping then maps every field`() {
        // Given
        val dto = airportDto()

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("MAD", result.iata)
        assertEquals("LEMD", result.icao)
        assertEquals("Madrid", result.name)
        assertEquals("Madrid", result.city)
        assertEquals("ES", result.countryCode)
    }

    @Test
    fun `given a short name with a dash when mapping then trims it`() {
        // Given
        val dto = airportDto { withShortName("-Agoncillo") }

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("Agoncillo", result.name)
    }

    @Test
    fun `given a blank short name when mapping then falls back to the full name`() {
        // Given
        val dto = airportDto {
            withShortName("  ")
            withName("Adolfo Suárez Madrid-Barajas")
        }

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("Adolfo Suárez Madrid-Barajas", result.name)
    }

    @Test
    fun `given missing optional fields when mapping then maps empty strings`() {
        // Given
        val dto = airportDto {
            withMunicipalityName(null)
            withCountryCode(null)
        }

        // When
        val result = dto.toDomain()

        // Then
        assertEquals("", result.city)
        assertEquals("", result.countryCode)
    }
}
