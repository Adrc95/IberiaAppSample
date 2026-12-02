package com.adrc95.iberia.presentation.flights.model

data class FlightDisplayModel(
    val number: String,
    val callSign: String?,
    val airline: String,
    val aircraft: String?,
    val registration: String?,
    val status: FlightStatusDisplayModel,
    val departure: FlightLegDisplayModel,
    val arrival: FlightLegDisplayModel,
    val durationMinutes: Int?,
)
