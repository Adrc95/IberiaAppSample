package com.adrc95.iberia.presentation.search

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.builder.airportDisplay
import com.adrc95.iberia.presentation.builder.recentFlightDisplay
import com.adrc95.iberia.presentation.builder.tripDatesDisplay
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import kotlinx.collections.immutable.persistentListOf
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SearchScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenEmptyState_whenScreenIsDisplayed_thenShowsHeroAndPlaceholders() {
        // When
        setContent()

        // Then
        composeTestRule.onNodeWithText(R.string.app_name.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.search_hero_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.route_panel_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.route_origin_placeholder.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.route_destination_placeholder.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.route_dates_placeholder.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.route_search_action.string()).assertIsDisplayed()
    }

    @Test
    fun whenOriginFieldIsClicked_thenEmitsCallback() {
        // Given
        var originClicked = false
        setContent(onOriginClick = { originClicked = true })

        // When
        composeTestRule.onNodeWithText(R.string.route_origin_placeholder.string()).performClick()

        // Then
        assertEquals(true, originClicked)
    }

    @Test
    fun whenDestinationFieldIsClicked_thenEmitsCallback() {
        // Given
        var destinationClicked = false
        setContent(onDestinationClick = { destinationClicked = true })

        // When
        composeTestRule.onNodeWithText(R.string.route_destination_placeholder.string()).performClick()

        // Then
        assertEquals(true, destinationClicked)
    }

    @Test
    fun whenDatesAreClicked_thenEmitsCallback() {
        // Given
        var datesClicked = false
        setContent(onDatesClick = { datesClicked = true })

        // When
        composeTestRule.onNodeWithText(R.string.route_dates_label.string()).performClick()

        // Then
        assertEquals(true, datesClicked)
    }

    @Test
    fun whenSwapIsClicked_thenEmitsCallback() {
        // Given
        var swapped = false
        setContent(onSwap = { swapped = true })

        // When
        composeTestRule.onNodeWithContentDescription(R.string.route_swap_description.string()).performClick()

        // Then
        assertEquals(true, swapped)
    }

    @Test
    fun whenOneWayIsSelected_thenEmitsTripType() {
        // Given
        var tripType: TripTypeDisplayModel? = null
        setContent(onTripTypeChange = { tripType = it })

        // When
        composeTestRule.onNodeWithText(R.string.trip_type_one_way.string()).performClick()

        // Then
        assertEquals(TripTypeDisplayModel.ONE_WAY, tripType)
    }

    @Test
    fun whenSearchIsClicked_thenEmitsCallback() {
        // Given
        var searched = false
        setContent(state = searchableState(), onSearch = { searched = true })

        // When
        composeTestRule.onNodeWithText(R.string.route_search_action.string()).performClick()

        // Then
        assertEquals(true, searched)
    }

    @Test
    fun whenSettingsIsClicked_thenEmitsCallback() {
        // Given
        var settingsClicked = false
        setContent(onOpenSettings = { settingsClicked = true })

        // When
        composeTestRule.onNodeWithTag(TestTags.SETTINGS_BUTTON).performClick()

        // Then
        assertEquals(true, settingsClicked)
    }

    @Test
    fun givenRecentFlights_whenScreenIsDisplayed_thenShowsThem() {
        // Given
        val recent = recentFlightDisplay()

        // When
        setContent(state = searchableState().copy(recentFlights = persistentListOf(recent)))
        scrollToRecentFlights()

        // Then
        composeTestRule.onNodeWithText(R.string.recent_flights_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(recent.number).assertIsDisplayed()
    }

    @Test
    fun whenRecentFlightIsClicked_thenEmitsIt() {
        // Given
        val recent = recentFlightDisplay()
        var clicked: RecentFlightDisplayModel? = null
        setContent(
            state = searchableState().copy(recentFlights = persistentListOf(recent)),
            onRecentFlightClick = { clicked = it },
        )

        // When
        scrollToRecentFlights()
        composeTestRule.onNodeWithText(recent.number).performClick()

        // Then
        assertEquals(recent, clicked)
    }

    @Test
    fun whenRecentFlightIsDeleted_thenEmitsIt() {
        // Given
        val recent = recentFlightDisplay()
        var deleted: RecentFlightDisplayModel? = null
        setContent(
            state = searchableState().copy(recentFlights = persistentListOf(recent)),
            onDeleteRecent = { deleted = it },
        )

        // When
        scrollToRecentFlights()
        composeTestRule
            .onNodeWithContentDescription(R.string.recent_flights_delete.string(recent.number))
            .performClick()

        // Then
        assertEquals(recent, deleted)
    }

    private fun setContent(
        state: SearchViewModel.SearchUiState = SearchViewModel.SearchUiState(),
        onTripTypeChange: (TripTypeDisplayModel) -> Unit = {},
        onSwap: () -> Unit = {},
        onSearch: () -> Unit = {},
        onOriginClick: () -> Unit = {},
        onDestinationClick: () -> Unit = {},
        onDatesClick: () -> Unit = {},
        onRecentFlightClick: (RecentFlightDisplayModel) -> Unit = {},
        onDeleteRecent: (RecentFlightDisplayModel) -> Unit = {},
        onOpenSettings: () -> Unit = {},
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                SearchScreen(
                    state = state,
                    onTripTypeChange = onTripTypeChange,
                    onSwap = onSwap,
                    onSearch = onSearch,
                    onOriginClick = onOriginClick,
                    onDestinationClick = onDestinationClick,
                    onDatesClick = onDatesClick,
                    onRecentFlightClick = onRecentFlightClick,
                    onDeleteRecent = onDeleteRecent,
                    onOpenSettings = onOpenSettings,
                )
            }
        }
    }

    private fun scrollToRecentFlights() {
        val recentFlightsIndex = 2
        composeTestRule.onNode(hasScrollToIndexAction()).performScrollToIndex(recentFlightsIndex)
    }

    private fun searchableState() = SearchViewModel.SearchUiState(
        origin = airportDisplay(),
        destination =
        airportDisplay {
            withIata("AGP")
            withName("Costa del Sol")
            withCity("Málaga")
        },
        dates = tripDatesDisplay(),
    )
}
