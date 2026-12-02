package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.flights.composable.FlightCard
import com.adrc95.iberia.presentation.flights.composable.FlightListSkeleton
import com.adrc95.iberia.presentation.flights.composable.RouteTabs

@Composable
internal fun InfoBlock(
    title: String,
    description: String,
) {
    Column(modifier = Modifier.padding(24.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
