package com.adrc95.iberia.domain.model

data class FlightDetail(
    val number: String,
    val callSign: String?,
    val airline: String,
    val aircraftModel: String?,
    val registration: String?,
    val modeS: String?,
    val photoUrl: String?,
    val photoAuthor: String?,
    val status: FlightStatus,
    val isCargo: Boolean,
    val codeshareStatus: String?,
    val departure: FlightDetailLeg,
    val arrival: FlightDetailLeg,
    val distanceKm: Int?,
    val distanceNm: Int?,
)
