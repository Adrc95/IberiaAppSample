package com.adrc95.iberia.presentation.airports.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adrc95.iberia.presentation.airports.AirportSearchViewModel
import com.adrc95.iberia.presentation.airports.AirportSelectScreen
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import kotlinx.collections.immutable.persistentListOf

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AirportSelectIdlePreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        AirportSelectScreen(
            state = AirportSearchViewModel.AirportSearchUiState(),
            onQueryChange = {},
            onBack = {},
            onAirportSelect = {},
            onUseCurrentLocation = {},
            onRetry = {},
            onLocationErrorShown = {},
            onOpenSettings = { _ -> },
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AirportSelectResultsPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        AirportSelectScreen(
            state = AirportSearchViewModel.AirportSearchUiState(
                query = "mad",
                hasSearched = true,
                airports = persistentListOf(
                    AirportDisplayModel("MAD", "Adolfo Suárez – Barajas", "Madrid", "ES"),
                    AirportDisplayModel("AGP", "Costa del Sol", "Málaga", "ES"),
                ),
            ),
            onQueryChange = {},
            onBack = {},
            onAirportSelect = {},
            onUseCurrentLocation = {},
            onRetry = {},
            onLocationErrorShown = {},
            onOpenSettings = { _ -> },
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AirportSelectLoadingPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        AirportSelectScreen(
            state = AirportSearchViewModel.AirportSearchUiState(query = "mad", isLoading = true),
            onQueryChange = {},
            onBack = {},
            onAirportSelect = {},
            onUseCurrentLocation = {},
            onRetry = {},
            onLocationErrorShown = {},
            onOpenSettings = { _ -> },
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AirportSelectNearbyPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        AirportSelectScreen(
            state = AirportSearchViewModel.AirportSearchUiState(
                isNearby = true,
                hasSearched = true,
                airports = persistentListOf(
                    AirportDisplayModel("MAD", "Adolfo Suárez – Barajas", "Madrid", "ES"),
                    AirportDisplayModel("ECV", "Cuatro Vientos", "Madrid", "ES"),
                ),
            ),
            onQueryChange = {},
            onBack = {},
            onAirportSelect = {},
            onUseCurrentLocation = {},
            onRetry = {},
            onLocationErrorShown = {},
            onOpenSettings = { _ -> },
        )
    }
}
