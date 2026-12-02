package com.adrc95.iberia.presentation.search.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adrc95.iberia.presentation.search.SearchScreen
import com.adrc95.iberia.presentation.search.SearchViewModel
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import java.time.LocalDate
import kotlinx.collections.immutable.persistentListOf

@Preview(
    showBackground = true,
    showSystemUi = true,
)
@Composable
private fun SearchScreenPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        SearchScreen(
            state = SearchViewModel.SearchUiState(recentFlights = previewRecentFlights),
            onTripTypeChange = {},
            onSwap = {},
            onSearch = {},
            onOriginClick = {},
            onDestinationClick = {},
            onDatesClick = {},
            onRecentFlightClick = {},
            onDeleteRecent = {},
            onOpenSettings = {},
        )
    }
}

private val previewRecentFlights = persistentListOf(
    RecentFlightDisplayModel(
        number = "IB2222",
        date = LocalDate.of(2026, 12, 3),
        route = "Madrid (MAD) \u2192 Logroño (RJL)",
        schedule = "03 Diciembre \u00b7 20:40",
        aircraftModel = "ATR 72",
    ),
)
