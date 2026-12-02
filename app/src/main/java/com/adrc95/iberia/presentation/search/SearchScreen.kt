package com.adrc95.iberia.presentation.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.TestTags
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.search.composable.HeroHeader
import com.adrc95.iberia.presentation.search.composable.RecentFlightsSection
import com.adrc95.iberia.presentation.search.composable.RouteSearchPanel
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    state: SearchViewModel.SearchUiState,
    onTripTypeChange: (TripTypeDisplayModel) -> Unit,
    onSwap: () -> Unit,
    onSearch: () -> Unit,
    onOriginClick: () -> Unit,
    onDestinationClick: () -> Unit,
    onDatesClick: () -> Unit,
    onRecentFlightClick: (RecentFlightDisplayModel) -> Unit,
    onDeleteRecent: (RecentFlightDisplayModel) -> Unit,
    onOpenSettings: () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.app_name),
                centerAligned = false,
                showDivider = false,
                actions = {
                    IconButton(
                        modifier = Modifier.testTag(TestTags.SETTINGS_BUTTON),
                        onClick = onOpenSettings,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = stringResource(id = R.string.search_settings_description),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 4.dp,
                bottom = 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            item(key = "hero") {
                HeroHeader()
            }
            item(key = "route_panel") {
                RouteSearchPanel(
                    state = state,
                    onTripTypeChange = onTripTypeChange,
                    onSwap = onSwap,
                    onSearch = onSearch,
                    onOriginClick = onOriginClick,
                    onDestinationClick = onDestinationClick,
                    onDatesClick = onDatesClick,
                )
            }
            if (state.recentFlights.isNotEmpty()) {
                item(key = "recent_flights") {
                    RecentFlightsSection(
                        flights = state.recentFlights,
                        onClick = onRecentFlightClick,
                        onDelete = onDeleteRecent,
                    )
                }
            }
        }
    }
}
