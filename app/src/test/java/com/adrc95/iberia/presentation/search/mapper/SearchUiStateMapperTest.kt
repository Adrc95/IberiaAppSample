package com.adrc95.iberia.presentation.search.mapper

import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchUiStateMapperTest {
    @Test
    fun `given a round trip when mapping then exposes the route and the dates`() {
        // Given
        val search = lastSearch()
        // When
        val state = search.toUiState()
        // Then
        assertEquals(TripTypeDisplayModel.ROUND_TRIP, state.tripType)
        assertEquals("MAD", state.origin?.iata)
        assertEquals("AGP", state.destination?.iata)
        assertNotNull(state.dates)
        assertTrue(state.canSearch)
    }

    @Test
    fun `given a one way search when mapping then there is no inbound date`() {
        // Given
        val search = lastSearch {
            withInboundDate(null)
            withIsRoundTrip(false)
        }
        // When
        val state = search.toUiState()
        // Then
        assertEquals(TripTypeDisplayModel.ONE_WAY, state.tripType)
        assertEquals("", state.dates?.inboundDay)
    }

    @Test
    fun `given a round trip without inbound date when mapping then repeats the outbound as return`() {
        // Given
        val search = lastSearch { withInboundDate(null) }
        // When
        val state = search.toUiState()
        // Then
        assertEquals(state.dates?.outboundDay, state.dates?.inboundDay)
        assertTrue(state.canSearch)
    }

    @Test
    fun `given a one way without inbound date when mapping then can search`() {
        // Given
        val search = lastSearch {
            withInboundDate(null)
            withIsRoundTrip(false)
        }
        // When
        val state = search.toUiState()
        // Then
        assertTrue(state.canSearch)
    }

    @Test
    fun `given a display airport when converting then keeps every field`() {
        // Given
        val airport = airportDisplay {
            withIata(MADRID.iata)
            withName(MADRID.name)
            withCity(MADRID.city)
            withCountry(MADRID.country)
        }
        // When
        val saved = airport.toSavedAirport()
        // Then
        assertEquals(airport.iata, saved.iata)
        assertEquals(airport.name, saved.name)
        assertEquals(airport.city, saved.city)
        assertEquals(airport.country, saved.country)
    }
}
