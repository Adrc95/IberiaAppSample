package com.adrc95.iberia.presentation.flights.model

import androidx.annotation.StringRes
import com.adrc95.iberia.R

enum class FlightFilter(
    @field:StringRes val label: Int,
    val status: FlightStatusKind?,
) {
    All(R.string.flights_filter_all, null),
    InFlight(R.string.flights_filter_in_flight, FlightStatusKind.InFlight),
    OnTime(R.string.flights_filter_on_time, FlightStatusKind.OnTime),
    Delayed(R.string.flights_filter_delayed, FlightStatusKind.Delayed),
}
