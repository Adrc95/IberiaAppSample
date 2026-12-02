package com.adrc95.iberia.presentation.flights

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.core.model.Loadable
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class FlightDetailScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenFailure_whenRetryIsClicked_thenEmitsCallback() {
        // Given
        var refreshed = false
        setContent(
            state = FlightDetailViewModel.FlightDetailUiState(result = Loadable.Failure(AppError.Connectivity)),
            onRefresh = { refreshed = true },
        )
        // Then
        composeTestRule.onNodeWithText(R.string.error_connectivity_title.string()).assertIsDisplayed()
        // When
        composeTestRule.onNodeWithText(R.string.action_retry.string()).performClick()
        assertEquals(true, refreshed)
    }

    @Test
    fun givenEmptySuccess_whenScreenIsDisplayed_thenShowsNotFoundMessage() {
        // When
        setContent(FlightDetailViewModel.FlightDetailUiState(result = Loadable.Success(null)))
        // Then
        composeTestRule.onNodeWithText(R.string.flight_detail_not_found.string()).assertIsDisplayed()
    }

    @Test
    fun givenFlight_whenScreenIsDisplayed_thenShowsTheDetail() {
        // When
        setContent(FlightDetailViewModel.FlightDetailUiState(result = Loadable.Success(flightDetail())))
        // Then
        composeTestRule.onNodeWithText("IB3137").assertIsDisplayed()
        composeTestRule.onNodeWithText("IBE3137").assertExists()
        composeTestRule.onNodeWithText(R.string.flight_detail_itinerary.string()).performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.flight_detail_open_map.string()).performScrollTo().assertIsDisplayed()
    }

    @Test
    fun whenOpenMapIsClicked_thenEmitsTheFlight() {
        // Given
        var opened: FlightDetailDisplayModel? = null
        setContent(
            state = FlightDetailViewModel.FlightDetailUiState(result = Loadable.Success(flightDetail())),
            onOpenMap = { opened = it },
        )
        // When
        composeTestRule.onNodeWithText(R.string.flight_detail_open_map.string()).performScrollTo().performClick()
        // Then
        assertEquals("IB 3137", opened?.number)
    }

    @Test
    fun whenRefreshIsClicked_thenEmitsCallback() {
        // Given
        var refreshed = false
        setContent(
            state = FlightDetailViewModel.FlightDetailUiState(result = Loadable.Success(flightDetail())),
            onRefresh = { refreshed = true },
        )
        // When
        composeTestRule.onNodeWithContentDescription(R.string.flight_detail_refresh.string()).performClick()
        // Then
        assertEquals(true, refreshed)
    }

    @Test
    fun whenBackIsClicked_thenEmitsCallback() {
        // Given
        var backClicked = false
        setContent(
            state = FlightDetailViewModel.FlightDetailUiState(result = Loadable.Success(flightDetail())),
            onBack = { backClicked = true },
        )
        // When
        composeTestRule.onNodeWithTag(TestTags.BACK_BUTTON).performClick()
        // Then
        assertEquals(true, backClicked)
    }

    private fun setContent(
        state: FlightDetailViewModel.FlightDetailUiState,
        onBack: () -> Unit = {},
        onRefresh: () -> Unit = {},
        onOpenSettings: () -> Unit = {},
        onOpenMap: (FlightDetailDisplayModel) -> Unit = {},
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                FlightDetailScreen(
                    state = state,
                    onBack = onBack,
                    onRefresh = onRefresh,
                    onOpenSettings = onOpenSettings,
                    onOpenMap = onOpenMap,
                )
            }
        }
    }
}
