package com.adrc95.iberia.presentation.settings

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import com.adrc95.iberia.testing.extension.string
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class SettingsScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun givenSystemMode_whenScreenIsDisplayed_thenShowsEveryThemeOption() {
        // When
        setContent(ThemeModeDisplayModel.System)
        // Then
        composeTestRule.onNodeWithText(R.string.settings_title.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.settings_appearance.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.theme_system.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.theme_light.string()).assertIsDisplayed()
        composeTestRule.onNodeWithText(R.string.theme_dark.string()).assertIsDisplayed()
    }

    @Test
    fun givenSystemMode_whenDarkIsClicked_thenEmitsIt() {
        // Given
        var selected: ThemeModeDisplayModel? = null
        setContent(ThemeModeDisplayModel.System, onThemeModeSelected = { selected = it })
        // When
        composeTestRule.onNodeWithText(R.string.theme_dark.string()).performClick()
        // Then
        assertEquals(ThemeModeDisplayModel.Dark, selected)
    }

    @Test
    fun whenBackIsClicked_thenEmitsCallback() {
        // Given
        var backClicked = false
        setContent(ThemeModeDisplayModel.Light, onBack = { backClicked = true })
        // When
        composeTestRule.onNodeWithTag(TestTags.BACK_BUTTON).performClick()
        // Then
        assertEquals(true, backClicked)
    }

    private fun setContent(
        themeMode: ThemeModeDisplayModel,
        onThemeModeSelected: (ThemeModeDisplayModel) -> Unit = {},
        onBack: () -> Unit = {},
    ) {
        composeTestRule.setContent {
            IberiaAppSampleTheme {
                SettingsScreen(
                    themeMode = themeMode,
                    onThemeModeSelected = onThemeModeSelected,
                    onBack = onBack,
                )
            }
        }
    }
}
