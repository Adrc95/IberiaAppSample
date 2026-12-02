package com.adrc95.iberia.presentation.core.mapper

import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.airport
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Test

class AirportMapperTest {
    @Test
    fun `given a domain airport when mapping then keeps the fields and resolves the country`() {
        // Given
        val airport = airport()

        // When
        val result = airport.toDisplayModel()

        // Then
        assertEquals("MAD", result.iata)
        assertEquals("Barajas", result.name)
        assertEquals("Madrid", result.city)
        assertEquals(Locale("", "ES").displayCountry, result.country)
    }

    @Test
    fun `given a blank country code when mapping then leaves an empty country`() {
        // Given
        val airport = airport { withCountryCode("") }

        // When
        val result = airport.toDisplayModel()

        // Then
        assertEquals("", result.country)
    }

    @Test
    fun `given a saved airport when mapping then keeps the stored country`() {
        // When
        val result = MADRID.toDisplayModel()

        // Then
        assertEquals(MADRID.country, result.country)
    }
}
