package com.adrc95.iberia.presentation.airports

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.airport
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Location
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.domain.usecase.GetCurrentLocationUseCase
import com.adrc95.iberia.domain.usecase.SearchAirportsByLocationUseCase
import com.adrc95.iberia.domain.usecase.SearchAirportsUseCase
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import com.adrc95.iberia.presentation.common.awaitUntil
import com.adrc95.iberia.presentation.core.PresentationConstants.SEARCH_DEBOUNCE_MILLIS
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalCoroutinesApi::class)
class AirportSearchViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var searchAirports: SearchAirportsUseCase

    @MockK
    private lateinit var searchAirportsByLocation: SearchAirportsByLocationUseCase

    @MockK
    private lateinit var getCurrentLocation: GetCurrentLocationUseCase

    private fun createViewModel() = AirportSearchViewModel(
        searchAirports = searchAirports,
        searchAirportsByLocation = searchAirportsByLocation,
        getCurrentLocation = getCurrentLocation,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
        val location = Location(latitude = 42.4606, longitude = -2.3201)
        coEvery { getCurrentLocation() } returns LocationResult.Available(location)
        coEvery { searchAirportsByLocation(any(), any()) } returns Result.Success(listOf(airport()))
        coEvery { searchAirports(any()) } returns Result.Success(listOf(airport()))
    }

    @Test
    fun `given a location when observing then shows the nearby airports`() = runTest(mainDispatcherRule.scheduler) {
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitUntil { it.isNearby && it.airports.isNotEmpty() }
            assertTrue(state.isNearby)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a query when typing then searches after the debounce`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isNearby }
            // When
            viewModel.onQueryChange("mad")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            // Then
            assertTrue(awaitUntil { it.hasSearched }.hasSearched)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a search in progress when a new query arrives then cancels the previous one`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val firstSearchDelayMillis = 1_000L
        val firstSearchCompleted = AtomicBoolean(false)
        coEvery { searchAirports("mad") } coAnswers {
            delay(firstSearchDelayMillis.milliseconds)
            firstSearchCompleted.set(true)
            Result.Success(listOf(airport()))
        }
        coEvery { searchAirports("mal") } returns Result.Success(listOf(airport { withIata("AGP") }))
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isNearby }
            // When
            viewModel.onQueryChange("mad")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            viewModel.onQueryChange("mal")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            // Then
            val state = awaitUntil { it.hasSearched && it.query == "mal" }
            assertEquals(listOf("AGP"), state.airports.map { it.iata })
            assertFalse(firstSearchCompleted.get())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given denied permission when asking for the location then reports the error`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getCurrentLocation() } returns LocationResult.PermissionDenied
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { !it.isNearby }
            // When
            viewModel.onUseCurrentLocation()
            // Then
            assertEquals(
                LocationErrorDisplayModel.PermissionDenied,
                awaitUntil { it.locationError != null }.locationError,
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a short query when typing then does not search`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isNearby }
            // When
            viewModel.onQueryChange("ma")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            // Then
            coVerify(exactly = 0) { searchAirports(any()) }
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a failing search when typing then exposes the error`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { searchAirports("mad") } returns Result.Error(AppError.Connectivity)
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isNearby }
            // When
            viewModel.onQueryChange("mad")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            // Then
            assertEquals(AppError.Connectivity, awaitUntil { it.error != null }.error)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given no matches when typing then marks the search as empty`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { searchAirports("mad") } returns Result.Success(emptyList())
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isNearby }
            // When
            viewModel.onQueryChange("mad")
            advanceTimeBy((SEARCH_DEBOUNCE_MILLIS + 1).milliseconds)
            // Then
            val state = awaitUntil { it.hasSearched }
            assertTrue(state.airports.isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
