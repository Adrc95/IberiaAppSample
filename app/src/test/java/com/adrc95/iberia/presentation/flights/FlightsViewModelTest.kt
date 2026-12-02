package com.adrc95.iberia.presentation.flights

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.MADRID
import com.adrc95.iberia.domain.builder.MALAGA
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flight
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.domain.model.FlightSearchCriteria
import com.adrc95.iberia.domain.usecase.GetFlightSearchCriteriaUseCase
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.SearchFlightsUseCase
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import com.adrc95.iberia.presentation.common.awaitUntil
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FlightsViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var getLastSearch: GetLastSearchUseCase

    @MockK
    private lateinit var searchFlights: SearchFlightsUseCase

    @MockK
    private lateinit var getFlightSearchCriteria: GetFlightSearchCriteriaUseCase

    private fun createViewModel() = FlightsViewModel(
        getLastSearch = getLastSearch,
        searchFlights = searchFlights,
        getFlightSearchCriteria = getFlightSearchCriteria,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
        every { getLastSearch() } returns flowOf(lastSearch())
        every { getFlightSearchCriteria(any(), any()) } returns
            FlightSearchCriteria(origin = MADRID, destination = MALAGA, date = OUTBOUND)
        coEvery { searchFlights(any(), any(), any()) } returns Result.Success(listOf(flight()))
    }

    @Test
    fun `given a complete route when loading then exposes the flights`() = runTest(mainDispatcherRule.scheduler) {
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitUntil { it.flights.isNotEmpty() }
            assertEquals(1, state.flights.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given an incomplete route when loading then marks the route as missing`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getFlightSearchCriteria(any(), any()) } returns
            FlightSearchCriteria(origin = null, destination = null, date = null)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertTrue(awaitUntil { it.isMissingRoute }.isMissingRoute)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a failure when loading then exposes the error`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { searchFlights(any(), any(), any()) } returns Result.Error(AppError.Connectivity)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertNotNull(awaitUntil { it.error != null }.error)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when selecting the return leg then searches the swapped route`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every {
            getFlightSearchCriteria(any(), FlightLegType.Return)
        } returns FlightSearchCriteria(origin = MALAGA, destination = MADRID, date = INBOUND)
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.flights.isNotEmpty() }
            // When
            viewModel.onLegSelected(FlightLegType.Return)
            advanceUntilIdle()
            // Then
            coVerify { searchFlights(MALAGA.iata, MADRID.iata, INBOUND) }
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given no flights when loading then marks the result as empty`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { searchFlights(any(), any(), any()) } returns Result.Success(emptyList())
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertTrue(awaitUntil { it.isEmpty }.isEmpty)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `when refreshing then searches the route again`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.flights.isNotEmpty() }
            // When
            viewModel.onRefresh()
            advanceUntilIdle()
            // Then
            coVerify(exactly = 2) { searchFlights(MADRID.iata, MALAGA.iata, OUTBOUND) }
            cancelAndIgnoreRemainingEvents()
        }
    }
}
