package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusKind
import com.adrc95.iberia.presentation.flights.model.StatusColors
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
internal fun Hero(flight: FlightDetailDisplayModel) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .background(MaterialTheme.colorScheme.primaryContainer, AppShapes.medium),
    ) {
        flight.photoUrl?.let { url ->
            AsyncImage(
                model = url,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f),
                        ),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(14.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = flight.number.replace(" ", ""),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onPrimary,
                )
                flight.callSign?.let { callSign ->
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
                        shape = AppShapes.small,
                    ) {
                        Text(
                            text = callSign,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                StatusBadge(flight.status)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = listOf(flight.airline, flight.aircraftLine)
                    .filter { it.isNotBlank() }
                    .joinToString(" • "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
            )
        }
    }
}

@Composable
private fun StatusBadge(status: FlightStatusDisplayModel) {
    val colors = status.kind.overlayColors()

    Surface(color = colors.container, shape = AppShapes.small) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = when (status.kind) {
                    FlightStatusKind.InFlight -> Icons.Filled.Flight
                    FlightStatusKind.Delayed -> Icons.Filled.Warning
                    else -> Icons.Filled.Schedule
                },
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = colors.content,
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = stringResource(status.label),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = colors.content,
            )
        }
    }
}

@Composable
private fun FlightStatusKind.overlayColors(): StatusColors = when (this) {
    FlightStatusKind.InFlight ->
        StatusColors(
            container = Color(0xFF22C55E).copy(alpha = 0.25f),
            content = Color(0xFF4ADE80),
        )

    FlightStatusKind.Delayed ->
        StatusColors(
            container = MaterialTheme.colorScheme.errorContainer,
            content = MaterialTheme.colorScheme.onErrorContainer,
        )

    FlightStatusKind.OnTime, FlightStatusKind.Finished ->
        StatusColors(
            container = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.2f),
            content = MaterialTheme.colorScheme.onPrimary,
        )
}
