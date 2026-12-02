package com.adrc95.iberia.presentation.settings.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adrc95.iberia.presentation.settings.SettingsScreen
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SettingsLightPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        SettingsScreen(
            themeMode = ThemeModeDisplayModel.Light,
            onThemeModeSelected = {},
            onBack = {},
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SettingsDarkPreview() {
    IberiaAppSampleTheme(darkTheme = true) {
        SettingsScreen(
            themeMode = ThemeModeDisplayModel.Dark,
            onThemeModeSelected = {},
            onBack = {},
        )
    }
}
