package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.flights.composable.FlightCard
import com.adrc95.iberia.presentation.flights.composable.FlightListSkeleton
import com.adrc95.iberia.presentation.flights.composable.RouteTabs
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightFilter

@Composable
internal fun FlightsList(
    modifier: Modifier = Modifier,
    flights: List<FlightDisplayModel>,
    onFlightClick: (String) -> Unit,
) {
    var filter by remember { mutableStateOf(FlightFilter.All) }

    val filtered =
        remember(flights, filter) {
            val kind = filter.status
            if (kind == null) flights else flights.filter { it.status.kind == kind }
        }

    Column(modifier = modifier) {
        FlightFilters(
            flights = flights,
            selected = filter,
            onSelect = { filter = it },
        )
        if (filtered.isEmpty()) {
            val isAll = filter == FlightFilter.All
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                InfoBlock(
                    title =
                    stringResource(
                        if (isAll) R.string.flights_empty_title else R.string.flights_filter_empty_title,
                    ),
                    description =
                    stringResource(
                        if (isAll) R.string.flights_empty_hint else R.string.flights_filter_empty_hint,
                    ),
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(filtered, key = { it.number + it.departure.time }) { flight ->
                    FlightCard(
                        flight = flight,
                        onClick = { onFlightClick(flight.number) },
                    )
                }
                item(key = "source") {
                    Text(
                        text = stringResource(id = R.string.flights_source),
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.outline,
                    )
                }
            }
        }
    }
}
