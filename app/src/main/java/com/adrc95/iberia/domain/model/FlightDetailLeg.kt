package com.adrc95.iberia.domain.model

data class FlightDetailLeg(
    val iata: String,
    val airportName: String?,
    val city: String?,
    val scheduled: String?,
    val revised: String?,
    val predicted: String?,
    val terminal: String?,
    val gate: String?,
    val checkInDesk: String?,
    val latitude: Double?,
    val longitude: Double?,
)
