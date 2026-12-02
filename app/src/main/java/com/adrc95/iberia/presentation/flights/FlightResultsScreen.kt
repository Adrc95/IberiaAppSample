package com.adrc95.iberia.presentation.flights

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.presentation.airports.composable.AirportErrorState
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.core.composable.CenteredBody
import com.adrc95.iberia.presentation.flights.composable.FlightListSkeleton
import com.adrc95.iberia.presentation.flights.composable.FlightsList
import com.adrc95.iberia.presentation.flights.composable.InfoBlock
import com.adrc95.iberia.presentation.flights.composable.RouteTabs
import com.adrc95.iberia.presentation.flights.mapper.toDateLabel
import java.time.LocalDate

@Composable
fun FlightResultsScreen(
    modifier: Modifier = Modifier,
    state: FlightsViewModel.FlightsUiState,
    onRefresh: () -> Unit,
    onOpenSettings: () -> Unit,
    onBack: () -> Unit,
    onLegSelected: (FlightLegType) -> Unit,
    onFlightClick: (String, LocalDate) -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.flights_title),
                centerAligned = false,
                showDivider = true,
                onBackClick = onBack,
                actions = {
                    IconButton(onClick = onOpenSettings) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = null,
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier =
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            RouteTabs(
                originIata = state.origin?.iata.orEmpty(),
                destinationIata = state.destination?.iata.orEmpty(),
                dateLabel = state.date?.toDateLabel().orEmpty(),
                returnDateLabel = state.returnDate?.toDateLabel() ?: stringResource(id = R.string.dates_no_date),
                selected = state.leg,
                hasReturn = state.hasReturn,
                onSelect = onLegSelected,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )

            when {
                state.isMissingRoute ->
                    CenteredBody(modifier = Modifier.weight(1f)) {
                        InfoBlock(
                            title = stringResource(id = R.string.flights_missing_title),
                            description = stringResource(id = R.string.flights_missing_hint),
                        )
                    }

                state.isInitial || state.isLoading ->
                    FlightListSkeleton(
                        modifier = Modifier.weight(1f),
                    )

                state.error != null -> {
                    val error = state.error
                    CenteredBody(modifier = Modifier.weight(1f)) {
                        AirportErrorState(error = error, onRetry = onRefresh)
                    }
                }

                state.isEmpty ->
                    CenteredBody(modifier = Modifier.weight(1f)) {
                        InfoBlock(
                            title = stringResource(id = R.string.flights_empty_title),
                            description = stringResource(id = R.string.flights_empty_hint),
                        )
                    }

                else ->
                    FlightsList(
                        flights = state.flights,
                        onFlightClick = { number ->
                            state.date?.let { date -> onFlightClick(number, date) }
                        },
                        modifier = Modifier.weight(1f),
                    )
            }
        }
    }
}
