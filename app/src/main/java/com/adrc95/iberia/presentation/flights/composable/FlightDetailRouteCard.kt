package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightDetailLegDisplayModel
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
internal fun RouteCard(flight: FlightDetailDisplayModel) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 1.dp,
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = stringResource(id = R.string.flight_detail_itinerary),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                LegTimes(flight.departure, alignEnd = false)
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.primary,
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(2.dp)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                    )
                }
                LegTimes(flight.arrival, alignEnd = true)
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceContainerHigh)
            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                LegAirport(
                    modifier = Modifier.weight(1f),
                    flight.departure,
                )
                LegAirport(
                    modifier = Modifier.weight(1f),
                    flight.arrival,
                    alignEnd = true,
                )
            }

            if (flight.checkInDesk.isNotBlank() || (flight.distanceKm != null || flight.distanceNm != null)) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.surfaceContainerHigh)
                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    if (flight.checkInDesk.isNotBlank()) {
                        MetaColumn(
                            label = stringResource(id = R.string.flight_detail_check_in),
                            value = flight.checkInDesk,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (flight.distanceKm != null || flight.distanceNm != null) {
                        MetaColumn(
                            label = stringResource(id = R.string.flight_detail_distance),
                            value = flight.distanceLabel(),
                            modifier = Modifier.weight(1f),
                            alignEnd = true,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LegTimes(
    leg: FlightDetailLegDisplayModel,
    alignEnd: Boolean,
) {
    Column(horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start) {
        Text(
            text = leg.time,
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = leg.iata,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary,
        )
        leg.revisedTime?.let { revised ->
            Text(
                text = revised,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

@Composable
private fun LegAirport(
    modifier: Modifier = Modifier,
    leg: FlightDetailLegDisplayModel,
    alignEnd: Boolean = false,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start,
    ) {
        Text(
            text =
            leg.city
                .takeIf { it.isNotBlank() }
                ?.let { city -> stringResource(id = R.string.flight_detail_city_airport, city, leg.airport) }
                ?: leg.airport,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = listOfNotNull(
                leg.terminal.takeIf { it.isNotBlank() }?.let { stringResource(id = R.string.flights_terminal, it) },
                leg.gate.takeIf { it.isNotBlank() }?.let { stringResource(id = R.string.flights_gate, it) },
            ).joinToString(" · "),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.outline,
        )
    }
}

@Composable
internal fun MetaColumn(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    alignEnd: Boolean = false,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = if (alignEnd) Alignment.End else Alignment.Start,
    ) {
        Text(
            text = label.uppercase(),
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}
