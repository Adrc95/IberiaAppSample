package com.adrc95.iberia.presentation.flights

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.builder.OUTBOUND
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.builder.flightDisplay
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import java.time.LocalDate
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class FlightResultsScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenFlights_whenScreenIsDisplayed_thenShowsTheResultAndTheRouteTabs() {
        // When
        setContent(resultsState())
        // Then
        composeTestRule.onNodeWithText(R.string.flights_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.flights_leg_outbound.string("MAD", "AGP")).assertIsDisplayed()
        composeTestRule.onNodeWithText("IB 3137").assertIsDisplayed()
        composeTestRule.onNodeWithText("Iberia").assertIsDisplayed()
    }

    @Test
    fun whenFlightIsClicked_thenEmitsItsNumberAndDate() {
        // Given
        var number: String? = null
        var date = LocalDate.MIN
        setContent(
            state = resultsState(),
            onFlightClick = { clickedNumber, clickedDate ->
                number = clickedNumber
                date = clickedDate
            },
        )
        // When
        composeTestRule.onNodeWithText("IB 3137").performClick()
        // Then
        assertEquals("IB 3137", number)
        assertEquals(OUTBOUND, date)
    }

    @Test
    fun givenReturnFlight_whenReturnTabIsClicked_thenEmitsTheLeg() {
        // Given
        var leg: FlightLegType? = null
        setContent(
            state = resultsState().copy(hasReturn = true, returnDate = OUTBOUND.plusDays(4)),
            onLegSelected = { leg = it },
        )
        // When
        composeTestRule.onNodeWithText(R.string.flights_leg_return.string("AGP", "MAD")).performClick()
        // Then
        assertEquals(FlightLegType.Return, leg)
    }

    @Test
    fun givenNoFlights_whenScreenIsDisplayed_thenShowsEmptyState() {
        // When
        setContent(resultsState().copy(flights = persistentListOf(), hasSearched = true))
        // Then
        composeTestRule.onNodeWithText(R.string.flights_empty_title.string()).assertIsDisplayed()
    }

    @Test
    fun givenMissingRoute_whenScreenIsDisplayed_thenShowsTheMessage() {
        // When
        setContent(
            FlightsViewModel.FlightsUiState(
                origin = null,
                destination = null,
                isMissingRoute = true,
            ),
        )
        // Then
        composeTestRule.onNodeWithText(R.string.flights_missing_title.string()).assertIsDisplayed()
    }

    @Test
    fun givenError_whenRetryIsClicked_thenEmitsCallback() {
        // Given
        var refreshed = false
        setContent(
            state = resultsState().copy(flights = persistentListOf(), error = AppError.Connectivity),
            onRefresh = { refreshed = true },
        )
        // Then
        composeTestRule.onNodeWithText(R.string.error_connectivity_title.string()).assertIsDisplayed()
        // When
        composeTestRule.onNodeWithText(R.string.action_retry.string()).performClick()
        assertEquals(true, refreshed)
    }

    @Test
    fun whenBackIsClicked_thenEmitsCallback() {
        // Given
        var backClicked = false
        setContent(resultsState(), onBack = { backClicked = true })
        // When
        composeTestRule.onNodeWithTag(TestTags.BACK_BUTTON).performClick()
        // Then
        assertEquals(true, backClicked)
    }

    private fun setContent(
        state: FlightsViewModel.FlightsUiState,
        onRefresh: () -> Unit = {},
        onOpenSettings: () -> Unit = {},
        onBack: () -> Unit = {},
        onLegSelected: (FlightLegType) -> Unit = {},
        onFlightClick: (String, LocalDate) -> Unit = { _, _ -> },
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                FlightResultsScreen(
                    state = state,
                    onRefresh = onRefresh,
                    onOpenSettings = onOpenSettings,
                    onBack = onBack,
                    onLegSelected = onLegSelected,
                    onFlightClick = onFlightClick,
                )
            }
        }
    }

    private fun resultsState() = FlightsViewModel.FlightsUiState(
        leg = FlightLegType.Outbound,
        origin = airportDisplay(),
        destination =
        airportDisplay {
            withIata("AGP")
            withName("Costa del Sol")
            withCity("Málaga")
        },
        date = OUTBOUND,
        flights = persistentListOf(flightDisplay()),
        hasSearched = true,
    )
}
