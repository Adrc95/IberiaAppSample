package com.adrc95.iberia.presentation.flights.model

data class FlightDetailLegDisplayModel(
    val iata: String,
    val airport: String,
    val city: String,
    val time: String,
    val revisedTime: String?,
    val terminal: String,
    val gate: String,
    val latitude: Double?,
    val longitude: Double?,
)
