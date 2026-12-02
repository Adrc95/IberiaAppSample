package com.adrc95.iberia.presentation.flights

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adrc95.iberia.presentation.flights.util.openFlightRoute

@Composable
fun FlightDetailRoute(
    viewModel: FlightDetailViewModel,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    FlightDetailScreen(
        state = state,
        onBack = onBack,
        onRefresh = viewModel::onRefresh,
        onOpenSettings = onOpenSettings,
        onOpenMap = { flight -> context.openFlightRoute(flight) },
    )
}
