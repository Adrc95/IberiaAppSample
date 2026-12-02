package com.adrc95.iberia.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Route : NavKey {
    @Serializable
    data object Search : Route

    @Serializable
    data object Dates : Route

    @Serializable
    data object Flights : Route

    @Serializable
    data object Settings : Route

    @Serializable
    data class FlightDetail(
        val number: String,
        val date: String,
    ) : Route

    @Serializable
    data class Airports(
        val field: AirportField,
        val excludedIata: String? = null,
    ) : Route
}
