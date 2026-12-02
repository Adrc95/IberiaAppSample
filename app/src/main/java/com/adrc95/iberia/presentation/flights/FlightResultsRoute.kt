package com.adrc95.iberia.presentation.flights

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.time.LocalDate

@Composable
fun FlightResultsRoute(
    viewModel: FlightsViewModel = hiltViewModel(),
    onOpenSettings: () -> Unit,
    onBack: () -> Unit,
    onFlightClick: (String, LocalDate) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    FlightResultsScreen(
        state = state,
        onBack = onBack,
        onRefresh = viewModel::onRefresh,
        onLegSelected = viewModel::onLegSelected,
        onOpenSettings = onOpenSettings,
        onFlightClick = onFlightClick,
    )
}
