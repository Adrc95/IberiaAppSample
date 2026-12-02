package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.PresentationConstants.MINUTES_PER_HOUR
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusKind
import com.adrc95.iberia.presentation.flights.model.colors
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
internal fun FlightCard(
    modifier: Modifier = Modifier,
    flight: FlightDisplayModel,
    onClick: () -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 1.dp,
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = flight.number,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        flight.callSign?.let { callSign ->
                            Spacer(modifier = Modifier.width(6.dp))
                            CallSignChip(callSign)
                        }
                    }
                    Text(
                        text = flight.airline,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = aircraftLabel(flight),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                StatusPill(flight.status)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = AppShapes.small,
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    LegColumn(
                        modifier = Modifier.width(92.dp),
                        flight = flight.departure,
                        label =
                        stringResource(
                            id = R.string.flights_departure_label,
                            flight.departure.airportIata,
                        ),
                        alignment = Alignment.Start,
                    )
                    CenterLeg(flight = flight, modifier = Modifier.weight(1f))
                    LegColumn(
                        modifier = Modifier.width(92.dp),
                        flight = flight.arrival,
                        label =
                        stringResource(
                            id = R.string.flights_arrival_label,
                            flight.arrival.airportIata,
                        ),
                        alignment = Alignment.End,
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text =
                stringResource(
                    id = R.string.flights_schedule,
                    flight.departure.time,
                    flight.arrival.time,
                ),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
            )
        }
    }
}

@Composable
private fun CallSignChip(callSign: String) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        shape = AppShapes.small,
    ) {
        Text(
            text = callSign,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun LegColumn(
    modifier: Modifier = Modifier,
    flight: FlightLegDisplayModel,
    label: String,
    alignment: Alignment.Horizontal,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment,
    ) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = flight.time,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
        val detail = legDetail(flight)
        if (detail.isNotBlank()) {
            Text(
                text = detail,
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.outline,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun CenterLeg(
    modifier: Modifier = Modifier,
    flight: FlightDisplayModel,
) {
    Column(
        modifier = modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        flight.durationMinutes?.let { minutes ->
            Text(
                text = stringResource(
                    id = R.string.flights_duration,
                    minutes / MINUTES_PER_HOUR,
                    minutes % MINUTES_PER_HOUR,
                ),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier =
                Modifier
                    .weight(1f)
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant),
            )
            Icon(
                imageVector = Icons.Filled.Flight,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = flight.status.kind.colors().content,
            )
            Box(
                modifier =
                Modifier
                    .weight(1f)
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outlineVariant),
            )
        }
    }
}

@Composable
private fun StatusPill(status: FlightStatusDisplayModel) {
    val colors = status.kind.colors()

    Surface(
        color = colors.container,
        shape = AppShapes.small,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector =
                when (status.kind) {
                    FlightStatusKind.InFlight -> Icons.Filled.Flight
                    FlightStatusKind.OnTime, FlightStatusKind.Finished -> Icons.Filled.Schedule
                    FlightStatusKind.Delayed -> Icons.Filled.Warning
                },
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = colors.content,
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text =
                stringResource(status.label),
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.content,
            )
        }
    }
}

@Composable
private fun legDetail(flight: FlightLegDisplayModel): String = listOfNotNull(
    flight.terminal?.let { stringResource(id = R.string.flights_terminal, it) },
    flight.gate?.let { stringResource(id = R.string.flights_gate, it) },
).joinToString(" • ")

@Composable
private fun aircraftLabel(flight: FlightDisplayModel): String = listOfNotNull(
    flight.aircraft?.takeIf { it.isNotBlank() },
    flight.registration?.takeIf { it.isNotBlank() }?.let { stringResource(id = R.string.flights_registration, it) },
).joinToString(" • ")
