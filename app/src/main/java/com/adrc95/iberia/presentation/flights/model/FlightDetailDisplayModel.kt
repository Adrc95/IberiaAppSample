package com.adrc95.iberia.presentation.flights.model

data class FlightDetailDisplayModel(
    val number: String,
    val callSign: String?,
    val airline: String,
    val aircraftLine: String,
    val status: FlightStatusDisplayModel,
    val photoUrl: String?,
    val photoAuthor: String?,
    val departure: FlightDetailLegDisplayModel,
    val arrival: FlightDetailLegDisplayModel,
    val checkInDesk: String,
    val distanceKm: Int?,
    val distanceNm: Int?,
    val aircraftModel: String,
    val registration: String,
    val modeS: String,
    val operator: String,
    val codeshareStatus: String?,
    val isCargo: Boolean,
)
