package com.adrc95.iberia.presentation.dates

import app.cash.turbine.test
import com.adrc95.iberia.domain.builder.INBOUND
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.builder.lastSearch
import com.adrc95.iberia.domain.model.TripDates
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.ResolveTripDatesUseCase
import com.adrc95.iberia.domain.usecase.SelectTripDateUseCase
import com.adrc95.iberia.presentation.common.MainDispatcherRule
import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class DataSelectionViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @MockK
    private lateinit var getLastSearch: GetLastSearchUseCase

    @MockK
    private lateinit var resolveTripDates: ResolveTripDatesUseCase

    @MockK
    private lateinit var selectTripDate: SelectTripDateUseCase

    private fun createViewModel() = DataSelectionViewModel(
        getLastSearch = getLastSearch,
        resolveTripDates = resolveTripDates,
        selectTripDate = selectTripDate,
    )

    @Before
    fun `set up`() {
        MockKAnnotations.init(this)
    }

    @Test
    fun `given round trip dates when observing then emits the resolved range`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getLastSearch() } returns flowOf(lastSearch())
        every { resolveTripDates(any(), any()) } returns TripDates(start = OUTBOUND, end = INBOUND)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitItem()
            assertEquals(OUTBOUND, state.startDate)
            assertEquals(INBOUND, state.endDate)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given one way when observing then there is no return date`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getLastSearch() } returns flowOf(lastSearch { withIsRoundTrip(false) })
        every { resolveTripDates(any(), any()) } returns TripDates(start = OUTBOUND, end = null)
        // When
        val viewModel = createViewModel()
        viewModel.uiState.test {
            // Then
            val state = awaitItem()
            assertEquals(OUTBOUND, state.startDate)
            assertNull(state.endDate)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `given a complete range when clicking a day then resolves the new selection`() = runTest(mainDispatcherRule.scheduler) {
        // Given
        every { getLastSearch() } returns flowOf(lastSearch())
        every { resolveTripDates(any(), any()) } returns TripDates(start = OUTBOUND, end = INBOUND)
        every { selectTripDate(any(), any(), any()) } returns TripDates(start = OUTBOUND, end = INBOUND)
        val viewModel = createViewModel()
        viewModel.uiState.test {
            awaitItem()
            // When
            viewModel.onDayClick(INBOUND)
            // Then
            verify {
                selectTripDate(
                    current = TripDates(start = OUTBOUND, end = INBOUND),
                    date = INBOUND,
                    isRoundTrip = true,
                )
            }
            cancelAndIgnoreRemainingEvents()
        }
    }
}
