package com.adrc95.iberia.presentation.flights.model

data class FlightLegDisplayModel(
    val airportIata: String,
    val time: String,
    val terminal: String?,
    val gate: String?,
)
