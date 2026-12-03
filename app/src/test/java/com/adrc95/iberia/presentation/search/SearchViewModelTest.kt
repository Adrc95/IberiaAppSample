package com.adrc95.iberia.presentation.search

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.MALAGA
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.builder.recentFlight
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.ObserveRecentFlightsUseCase
import com.adrc95.iberia.domain.usecase.RemoveRecentFlightUseCase
import com.adrc95.iberia.domain.usecase.SaveLastSearchUseCase
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.builder.recentFlightDisplay
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import com.adrc95.iberia.presentation.common.awaitUntil
import com.adrc95.iberia.presentation.navigation.AirportField
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel
import io.mockk.MockKAnnotations
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.just
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var getLastSearch: GetLastSearchUseCase

    @MockK
    private lateinit var saveLastSearch: SaveLastSearchUseCase

    @MockK
    private lateinit var observeRecentFlights: ObserveRecentFlightsUseCase

    @MockK
    private lateinit var removeRecentFlight: RemoveRecentFlightUseCase

    private fun createViewModel() = SearchViewModel(
        getLastSearch = getLastSearch,
        saveLastSearch = saveLastSearch,
        observeRecentFlights = observeRecentFlights,
        removeRecentFlight = removeRecentFlight,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
        every { getLastSearch() } returns flowOf(lastSearch())
        every { observeRecentFlights() } returns flowOf(emptyList())
        coEvery { saveLastSearch(any()) } just Runs
        coEvery { removeRecentFlight(any(), any()) } just Runs
    }

    @Test
    fun `given a saved route when observing then exposes it and allows searching`() = runTest(mainDispatcherRule.scheduler) {
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitUntil { it.origin != null }
            assertTrue(state.canSearch)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given no route when observing then searching is disabled`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getLastSearch() } returns flowOf(
            lastSearch {
                withOrigin(null)
                withDestination(null)
            },
        )

        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertFalse(awaitItem().canSearch)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given one way when changing the trip type then keeps the stored return date`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onTripTypeChange(TripTypeDisplayModel.ONE_WAY)
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(
                match { saved -> !saved.isRoundTrip && saved.inboundDate == INBOUND },
            )
        }
    }

    @Test
    fun `when swapping then saves the airports exchanged`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onSwap()
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(
                match { saved -> saved.origin?.iata == MALAGA.iata && saved.destination?.iata == MADRID.iata },
            )
        }
    }

    @Test
    fun `when selecting a destination then saves it`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onAirportSelected(
            field = AirportField.DESTINATION,
            airport = airportDisplay {
                withIata(MALAGA.iata)
                withName(MALAGA.name)
                withCity(MALAGA.city)
                withCountry(MALAGA.country)
            },
        )
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(match { saved -> saved.destination?.iata == MALAGA.iata })
        }
    }

    @Test
    fun `when removing a recent flight then the use case receives its number and date`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        val recent = recentFlightDisplay()
        // When
        viewModel.onRemoveRecentFlight(recent)
        advanceUntilIdle()
        // Then
        coVerify { removeRecentFlight("IB 3137", OUTBOUND) }
    }

    @Test
    fun `when dates are selected then the search stores both dates`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onDatesSelected(outbound = OUTBOUND, inbound = INBOUND, isOneWay = false)
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(
                match { saved -> saved.outboundDate == OUTBOUND && saved.inboundDate == INBOUND },
            )
        }
    }

    @Test
    fun `when a round trip has only the outbound date then uses it as return`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onDatesSelected(outbound = OUTBOUND, inbound = null, isOneWay = false)
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(
                match { saved -> saved.outboundDate == OUTBOUND && saved.inboundDate == OUTBOUND },
            )
        }
    }

    @Test
    fun `when a one way has only the outbound date then keeps the return empty`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        // When
        viewModel.onDatesSelected(outbound = OUTBOUND, inbound = null, isOneWay = true)
        advanceUntilIdle()
        // Then
        coVerify {
            saveLastSearch(
                match { saved -> saved.outboundDate == OUTBOUND && saved.inboundDate == null },
            )
        }
    }

    @Test
    fun `when there are recent flights then exposes them in the state`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { observeRecentFlights() } returns flowOf(listOf(recentFlight()))
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertTrue(awaitUntil { it.recentFlights.isNotEmpty() }.recentFlights.isNotEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
