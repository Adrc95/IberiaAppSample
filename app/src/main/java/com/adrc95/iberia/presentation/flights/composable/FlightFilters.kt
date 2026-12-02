package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.flights.composable.FlightCard
import com.adrc95.iberia.presentation.flights.composable.FlightListSkeleton
import com.adrc95.iberia.presentation.flights.composable.RouteTabs
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightFilter

@Composable
internal fun FlightFilters(
    flights: List<FlightDisplayModel>,
    selected: FlightFilter,
    onSelect: (FlightFilter) -> Unit,
) {
    Row(
        modifier =
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FlightFilter.entries.forEach { filter ->
            val status = filter.status
            val count = if (status == null) flights.size else flights.count { it.status.kind == status }
            FilterChip(
                selected = filter == selected,
                onClick = { onSelect(filter) },
                colors =
                FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.onSurface,
                    selectedLabelColor = MaterialTheme.colorScheme.surface,
                ),
                label = {
                    Text(
                        text = "${stringResource(id = filter.label)} ($count)",
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
            )
        }
    }
}
