package com.adrc95.iberia.presentation.flights

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.usecase.GetFlightDetailUseCase
import com.adrc95.iberia.domain.usecase.SaveRecentFlightUseCase
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import com.adrc95.iberia.presentation.common.awaitUntil
import com.adrc95.iberia.presentation.core.model.Loadable
import com.adrc95.iberia.presentation.flights.FlightDetailViewModel.FlightDetailUiState
import com.adrc95.iberia.presentation.navigation.Route
import io.mockk.MockKAnnotations
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.impl.annotations.MockK
import io.mockk.just
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class FlightDetailViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var getFlightDetail: GetFlightDetailUseCase

    @MockK
    private lateinit var saveRecentFlight: SaveRecentFlightUseCase

    private val detail = flightDetail()
    private val navKey = Route.FlightDetail(number = detail.number, date = OUTBOUND.toString())

    private fun createViewModel() = FlightDetailViewModel(
        navKey = navKey,
        getFlightDetail = getFlightDetail,
        saveRecentFlight = saveRecentFlight,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
        coEvery { saveRecentFlight(any()) } just Runs
    }

    @Test
    fun `given an existing flight when loading then emits the detail`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, false) } returns Result.Success(detail)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitUntil { it.isLoaded }
            assertEquals(detail, (state.result as Loadable.Success).data)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a missing flight when loading then emits success without data`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, false) } returns Result.Success(null)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertEquals(null, (awaitUntil { it.isLoaded }.result as Loadable.Success).data)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a failure when loading then emits the error`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, false) } returns Result.Error(AppError.Connectivity)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            assertTrue(awaitUntil { it.isLoaded }.result is Loadable.Failure)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given the detail loaded when refreshing then requests it again without cache`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, any()) } returns Result.Success(detail)
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isLoaded }
            // When
            viewModel.onRefresh()
            advanceUntilIdle()
            awaitUntil { it.isLoaded }
            // Then
            coVerify(exactly = 1) { getFlightDetail(detail.number, OUTBOUND, true) }
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given an existing flight when loading then stores it as recent`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, false) } returns Result.Success(detail)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isLoaded }
            // Then
            coVerify { saveRecentFlight(match { recent -> recent.number == detail.number }) }
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a missing flight when loading then does not store any recent`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        coEvery { getFlightDetail(detail.number, OUTBOUND, false) } returns Result.Success(null)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitUntil { it.isLoaded }
            // Then
            coVerify(exactly = 0) { saveRecentFlight(any()) }
            cancelAndIgnoreRemainingEvents()
        }
    }

    private val FlightDetailUiState.isLoaded: Boolean get() = result is Loadable.Success || result is Loadable.Failure
}
