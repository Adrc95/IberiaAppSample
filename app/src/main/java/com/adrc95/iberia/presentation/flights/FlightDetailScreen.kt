package com.adrc95.iberia.presentation.flights

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.airports.composable.AirportErrorState
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.core.model.Loadable
import com.adrc95.iberia.presentation.flights.composable.DetailContent
import com.adrc95.iberia.presentation.flights.composable.DetailMessage
import com.adrc95.iberia.presentation.flights.composable.DetailSkeleton
import com.adrc95.iberia.presentation.flights.mapper.toDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel

@Composable
fun FlightDetailScreen(
    modifier: Modifier = Modifier,
    state: FlightDetailViewModel.FlightDetailUiState,
    onBack: () -> Unit,
    onRefresh: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenMap: (FlightDetailDisplayModel) -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.flight_detail_title),
                centerAligned = false,
                showDivider = true,
                onBackClick = onBack,
                actions = {
                    IconButton(onClick = onRefresh) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = stringResource(id = R.string.flight_detail_refresh),
                        )
                    }
                    IconButton(onClick = onOpenSettings) {
                        Icon(imageVector = Icons.Filled.Settings, contentDescription = null)
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when (val result = state.result) {
                Loadable.Idle, Loadable.Loading -> DetailSkeleton()

                is Loadable.Failure ->
                    AirportErrorState(
                        error = result.error,
                        onRetry = onRefresh,
                    )

                is Loadable.Success -> {
                    val flight = result.data?.toDisplayModel()

                    if (flight == null) {
                        DetailMessage(
                            title = stringResource(id = R.string.flight_detail_not_found),
                            description = stringResource(id = R.string.flight_detail_not_found_hint),
                        )
                    } else {
                        DetailContent(
                            flight = flight,
                            updatedAtMillis = state.updatedAtMillis,
                            onOpenMap = { onOpenMap(flight) },
                        )
                    }
                }
            }
        }
    }
}
