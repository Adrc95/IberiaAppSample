package com.adrc95.iberia.presentation.airports

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adrc95.iberia.presentation.airports.model.LocationDestination
import com.adrc95.iberia.presentation.airports.util.openAppSettings
import com.adrc95.iberia.presentation.airports.util.openLocationSettings
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel

@Composable
fun AirportSelectRoute(
    excludedIata: String? = null,
    viewModel: AirportSearchViewModel = hiltViewModel(),
    onAirportSelect: (AirportDisplayModel) -> Unit,
    onBack: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission(),
        ) { granted ->
            if (granted) {
                viewModel.onUseCurrentLocation()
            } else {
                viewModel.onLocationPermissionDenied()
            }
        }
    AirportSelectScreen(
        state = state,
        excludedIata = excludedIata,
        onQueryChange = viewModel::onQueryChange,
        onBack = onBack,
        onAirportSelect = onAirportSelect,
        onUseCurrentLocation = {
            permissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        },
        onRetry = viewModel::onRetry,
        onLocationErrorShown = viewModel::onLocationErrorShown,
        onOpenSettings = { destination ->
            when (destination) {
                LocationDestination.AppSettings -> context.openAppSettings()
                LocationDestination.DeviceSettings -> context.openLocationSettings()
            }
        },
    )
}
