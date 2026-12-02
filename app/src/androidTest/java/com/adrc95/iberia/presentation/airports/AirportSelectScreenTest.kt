package com.adrc95.iberia.presentation.airports

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.presentation.airports.model.LocationDestination
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class AirportSelectScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenIdleState_whenScreenIsDisplayed_thenShowsLocationCard() {
        // When
        setContent(AirportSearchViewModel.AirportSearchUiState())
        // Then
        composeTestRule.onNodeWithText(R.string.airports_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.airports_use_location.string()).assertIsDisplayed()
    }

    @Test
    fun givenAirports_whenScreenIsDisplayed_thenShowsTheResults() {
        // When
        setContent(resultsState())
        // Then
        composeTestRule.onNodeWithText("Barajas").assertIsDisplayed()
        composeTestRule.onNodeWithText("Costa del Sol").assertIsDisplayed()
    }

    @Test
    fun whenAirportIsClicked_thenEmitsIt() {
        // Given
        var selected: AirportDisplayModel? = null
        setContent(resultsState(), onAirportSelect = { selected = it })
        // When
        composeTestRule.onNodeWithText("Barajas").performClick()
        // Then
        assertEquals("MAD", selected?.iata)
    }

    @Test
    fun givenNoResults_whenScreenIsDisplayed_thenShowsEmptyState() {
        // When
        setContent(
            AirportSearchViewModel.AirportSearchUiState(
                query = "zzz",
                hasSearched = true,
            ),
        )
        // Then
        composeTestRule.onNodeWithText(R.string.airports_empty_title.string()).assertIsDisplayed()
    }

    @Test
    fun givenError_whenRetryIsClicked_thenEmitsCallback() {
        // Given
        var retried = false
        setContent(
            AirportSearchViewModel.AirportSearchUiState(error = AppError.Connectivity),
            onRetry = { retried = true },
        )
        // Then
        composeTestRule.onNodeWithText(R.string.error_connectivity_title.string()).assertIsDisplayed()
        // When
        composeTestRule.onNodeWithText(R.string.action_retry.string()).performClick()
        assertEquals(true, retried)
    }

    @Test
    fun whenQueryIsTyped_thenEmitsTheNewQuery() {
        // Given
        var query = ""
        setContent(AirportSearchViewModel.AirportSearchUiState(), onQueryChange = { query = it })
        // When
        composeTestRule.onNode(hasSetTextAction()).performTextInput("mad")
        // Then
        assertEquals("mad", query)
    }

    @Test
    fun givenLocationError_whenScreenIsDisplayed_thenShowsTheDialog() {
        // When
        setContent(
            AirportSearchViewModel.AirportSearchUiState(
                locationError = LocationErrorDisplayModel.PermissionDenied,
            ),
        )
        // Then
        composeTestRule.onNodeWithText(R.string.location_permission_title.string()).assertIsDisplayed()
    }

    @Test
    fun whenBackIsClicked_thenEmitsCallback() {
        // Given
        var backClicked = false
        setContent(AirportSearchViewModel.AirportSearchUiState(), onBack = { backClicked = true })
        // When
        composeTestRule.onNodeWithTag(TestTags.BACK_BUTTON).performClick()
        // Then
        assertEquals(true, backClicked)
    }

    private fun setContent(
        state: AirportSearchViewModel.AirportSearchUiState,
        onQueryChange: (String) -> Unit = {},
        onBack: () -> Unit = {},
        onAirportSelect: (AirportDisplayModel) -> Unit = {},
        onUseCurrentLocation: () -> Unit = {},
        onRetry: () -> Unit = {},
        onLocationErrorShown: () -> Unit = {},
        onOpenSettings: (LocationDestination) -> Unit = {},
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                AirportSelectScreen(
                    state = state,
                    onQueryChange = onQueryChange,
                    onBack = onBack,
                    onAirportSelect = onAirportSelect,
                    onUseCurrentLocation = onUseCurrentLocation,
                    onRetry = onRetry,
                    onLocationErrorShown = onLocationErrorShown,
                    onOpenSettings = onOpenSettings,
                )
            }
        }
    }

    private fun resultsState() = AirportSearchViewModel.AirportSearchUiState(
        query = "ma",
        airports =
        persistentListOf(
            airportDisplay(),
            airportDisplay {
                withIata("AGP")
                withName("Costa del Sol")
                withCity("Málaga")
            },
        ),
        hasSearched = true,
    )
}
