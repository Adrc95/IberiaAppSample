package com.adrc95.iberia.presentation.airports.mapper

import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.core.model.Loadable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AirportUiStateMapperTest {
    @Test
    fun `given a blank query and nearby airports when mapping then shows them`() {
        // Given
        val madrid = airportDisplay()
        // When
        val state = toUiState(
            query = "",
            text = Loadable.Idle,
            nearby = Loadable.Success(listOf(madrid)),
            locationError = null,
        )
        // Then
        assertTrue(state.isNearby)
        assertEquals(listOf(madrid), state.airports)
    }

    @Test
    fun `given a query when mapping then shows the text results`() {
        // Given
        val madrid = airportDisplay()
        val malaga = airportDisplay {
            withIata("AGP")
            withName("Costa del Sol")
            withCity("Málaga")
        }
        // When
        val state = toUiState(
            query = "mad",
            text = Loadable.Success(listOf(madrid)),
            nearby = Loadable.Success(listOf(malaga)),
            locationError = null,
        )
        // Then
        assertEquals(listOf(madrid), state.airports)
        assertEquals("mad", state.query)
    }

    @Test
    fun `given a loading request when mapping then marks the state as loading`() {
        // When
        val state = toUiState(
            query = "",
            text = Loadable.Idle,
            nearby = Loadable.Loading,
            locationError = null,
        )

        // Then
        assertTrue(state.isLoading)
    }

    @Test
    fun `given a failing text search when mapping then exposes the error`() {
        // When
        val state = toUiState(
            query = "mad",
            text = Loadable.Failure(AppError.Connectivity),
            nearby = Loadable.Idle,
            locationError = null,
        )
        // Then
        assertEquals(AppError.Connectivity, state.error)
    }

    @Test
    fun `given no data when mapping then the state is idle`() {
        // When
        val state = toUiState(
            query = "",
            text = Loadable.Idle,
            nearby = Loadable.Idle,
            locationError = null,
        )
        // Then
        assertTrue(state.isIdle)
    }
}
