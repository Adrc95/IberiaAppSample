package com.adrc95.iberia.presentation.dates

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class DateSelectionScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenNoDates_whenScreenIsDisplayed_thenShowsBothLegsAndConfirm() {
        // Given
        val today = LocalDate.of(2026, 12, 3)
        // When
        setContent(DataSelectionViewModel.DateSelectionUiState(today = today))
        // Then
        composeTestRule.onNodeWithText(R.string.dates_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.dates_outbound.string().uppercase()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.dates_return.string().uppercase()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.dates_none.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.dates_confirm.string()).assertIsDisplayed()
    }

    @Test
    fun givenOneWay_whenScreenIsDisplayed_thenDoesNotAskForReturn() {
        // Given
        val today = LocalDate.of(2026, 12, 3)
        // When
        setContent(DataSelectionViewModel.DateSelectionUiState(today = today, isOneWay = true))
        // Then
        composeTestRule.onNodeWithText(R.string.dates_no_return.string().uppercase()).assertIsDisplayed()
    }

    @Test
    fun whenConfirmIsClicked_thenEmitsCallback() {
        // Given
        val today = LocalDate.of(2026, 12, 3)
        var confirmed = false
        setContent(
            state = DataSelectionViewModel.DateSelectionUiState(today = today),
            onConfirm = { confirmed = true },
        )
        // When
        composeTestRule.onNodeWithText(R.string.dates_confirm.string()).performClick()
        // Then
        assertEquals(true, confirmed)
    }

    @Test
    fun whenBackIsClicked_thenEmitsCallback() {
        // Given
        val today = LocalDate.of(2026, 12, 3)
        var backClicked = false
        setContent(
            state = DataSelectionViewModel.DateSelectionUiState(today = today),
            onBack = { backClicked = true },
        )
        // When
        composeTestRule.onNodeWithTag(TestTags.BACK_BUTTON).performClick()
        // Then
        assertEquals(true, backClicked)
    }

    private fun setContent(
        state: DataSelectionViewModel.DateSelectionUiState,
        onBack: () -> Unit = {},
        onDayClick: (LocalDate) -> Unit = {},
        onConfirm: () -> Unit = {},
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                DateSelectionScreen(
                    state = state,
                    onBack = onBack,
                    onDayClick = onDayClick,
                    onConfirm = onConfirm,
                )
            }
        }
    }
}
