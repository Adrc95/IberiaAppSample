package com.adrc95.iberia.domain.model

data class FlightLeg(
    val airportIata: String,
    val airportName: String,
    val time: String,
    val terminal: String?,
    val gate: String?,
)
