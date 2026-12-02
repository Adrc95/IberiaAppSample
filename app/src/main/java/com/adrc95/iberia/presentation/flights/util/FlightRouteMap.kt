package com.adrc95.iberia.presentation.flights.util

import android.content.Context
import com.adrc95.iberia.presentation.core.util.openRoute
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel

fun Context.openFlightRoute(flight: FlightDetailDisplayModel) {
    val destinationLatitude = flight.arrival.latitude ?: return
    val destinationLongitude = flight.arrival.longitude ?: return

    openRoute(
        destinationLatitude = destinationLatitude,
        destinationLongitude = destinationLongitude,
        originLatitude = flight.departure.latitude,
        originLongitude = flight.departure.longitude,
    )
}
