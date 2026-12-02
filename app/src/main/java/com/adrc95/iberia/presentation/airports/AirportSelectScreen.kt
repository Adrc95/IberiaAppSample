package com.adrc95.iberia.presentation.airports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.airports.composable.AirportEmptyState
import com.adrc95.iberia.presentation.airports.composable.AirportErrorState
import com.adrc95.iberia.presentation.airports.composable.AirportIdleHint
import com.adrc95.iberia.presentation.airports.composable.AirportList
import com.adrc95.iberia.presentation.airports.composable.AirportListSkeleton
import com.adrc95.iberia.presentation.airports.composable.AirportSearchField
import com.adrc95.iberia.presentation.airports.composable.IdleContent
import com.adrc95.iberia.presentation.airports.composable.LocationErrorDialog
import com.adrc95.iberia.presentation.airports.composable.SectionTitle
import com.adrc95.iberia.presentation.airports.model.LocationDestination
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.core.composable.CenteredBody
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel

@Composable
fun AirportSelectScreen(
    modifier: Modifier = Modifier,
    state: AirportSearchViewModel.AirportSearchUiState,
    excludedIata: String? = null,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onAirportSelect: (AirportDisplayModel) -> Unit,
    onUseCurrentLocation: () -> Unit,
    onRetry: () -> Unit,
    onLocationErrorShown: () -> Unit,
    onOpenSettings: (LocationDestination) -> Unit,
) {
    state.locationError?.let { error ->
        LocationErrorDialog(
            error = error,
            onDismiss = onLocationErrorShown,
            onOpenSettings = onOpenSettings,
        )
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.airports_title),
                centerAligned = false,
                showDivider = false,
                onBackClick = onBack,
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier =
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                AirportSearchField(
                    query = state.query,
                    onQueryChange = onQueryChange,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                )
                val error = state.error

                when {
                    state.isIdle && state.query.isBlank() ->
                        IdleContent(
                            onUseCurrentLocation = onUseCurrentLocation,
                            modifier = Modifier.weight(1f),
                        )

                    state.isIdle ->
                        CenteredBody(modifier = Modifier.weight(1f)) {
                            AirportIdleHint()
                        }

                    error != null ->
                        CenteredBody(modifier = Modifier.weight(1f)) {
                            AirportErrorState(error = error, onRetry = onRetry)
                        }

                    state.hasSearched && state.airports.isEmpty() -> {
                        CenteredBody(modifier = Modifier.weight(1f)) {
                            AirportEmptyState()
                        }
                    }

                    else ->
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (state.isLoading) {
                                item(key = "loading") {
                                    AirportListSkeleton(
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                    )
                                }
                            } else {
                                if (state.isNearby) {
                                    item(key = "nearby_title") {
                                        SectionTitle(
                                            text = stringResource(id = R.string.airports_nearby_title),
                                        )
                                    }
                                }
                                item(key = "results") {
                                    AirportList(
                                        airports = state.airports,
                                        excludedIata = excludedIata,
                                        onSelect = onAirportSelect,
                                        modifier = Modifier.padding(horizontal = 16.dp),
                                    )
                                }
                            }
                        }
                }
            }
        }
    }
}
