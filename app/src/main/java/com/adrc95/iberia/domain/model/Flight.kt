package com.adrc95.iberia.domain.model

data class Flight(
    val number: String,
    val callSign: String?,
    val airline: String,
    val aircraft: String?,
    val registration: String?,
    val status: FlightStatus,
    val durationMinutes: Int?,
    val departure: FlightLeg,
    val arrival: FlightLeg,
)
