package com.adrc95.iberia.presentation.flights.model

import androidx.annotation.StringRes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.adrc95.iberia.R

enum class FlightStatusDisplayModel(
    @field:StringRes val label: Int,
    val kind: FlightStatusKind,
) {
    Scheduled(R.string.flight_status_scheduled, FlightStatusKind.OnTime),
    Departed(R.string.flight_status_departed, FlightStatusKind.InFlight),
    Arrived(R.string.flight_status_arrived, FlightStatusKind.Finished),
    Delayed(R.string.flight_status_delayed, FlightStatusKind.Delayed),
    Cancelled(R.string.flight_status_cancelled, FlightStatusKind.Delayed),
    Diverted(R.string.flight_status_diverted, FlightStatusKind.Delayed),
    Unknown(R.string.flight_status_unknown, FlightStatusKind.OnTime),
}

enum class FlightStatusKind {
    InFlight,
    OnTime,
    Delayed,
    Finished,
}

@Composable
fun FlightStatusKind.colors(): StatusColors = when (this) {
    FlightStatusKind.InFlight ->
        StatusColors(
            container = MaterialTheme.colorScheme.primaryContainer,
            content = MaterialTheme.colorScheme.primary,
        )

    FlightStatusKind.OnTime, FlightStatusKind.Finished ->
        StatusColors(
            container = MaterialTheme.colorScheme.surfaceContainer,
            content = MaterialTheme.colorScheme.onSurface,
        )

    FlightStatusKind.Delayed ->
        StatusColors(
            container = MaterialTheme.colorScheme.errorContainer,
            content = MaterialTheme.colorScheme.onErrorContainer,
        )
}
