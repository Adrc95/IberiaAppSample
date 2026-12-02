package com.adrc95.iberia.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.settings.composable.ThemeOption
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    themeMode: ThemeModeDisplayModel,
    onThemeModeSelected: (ThemeModeDisplayModel) -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.settings_title),
                centerAligned = false,
                showDivider = true,
                onBackClick = onBack,
            )
        },
    ) { innerPadding ->
        Column(
            modifier =
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(id = R.string.settings_appearance),
                modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )

            ThemeModeDisplayModel.entries.forEach { mode ->
                ThemeOption(
                    mode = mode,
                    selected = mode == themeMode,
                    onClick = { onThemeModeSelected(mode) },
                )
            }
        }
    }
}
