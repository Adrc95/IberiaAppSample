package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.model.FlightDetailLeg
import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightDetailLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel

fun FlightDetail.toDisplayModel(): FlightDetailDisplayModel = FlightDetailDisplayModel(
    number = number,
    callSign = callSign,
    airline = airline,
    aircraftLine = listOfNotNull(
        registration?.takeIf { it.isNotBlank() },
        aircraftModel.toShortModel().takeIf { it.isNotBlank() },
    ).joinToString(" \u2022 "),
    status = status.toDisplayModel(),
    photoUrl = photoUrl,
    photoAuthor = photoAuthor?.takeIf { it.isNotBlank() },
    departure = departure.toDisplayModel(),
    arrival = arrival.toDisplayModel(),
    checkInDesk = departure.checkInDesk?.takeIf { it.isNotBlank() }.orEmpty(),
    distanceKm = distanceKm,
    distanceNm = distanceNm,
    aircraftModel = aircraftModel.toShortModel(),
    registration = registration.orEmpty(),
    modeS = modeS.orEmpty(),
    operator = airline,
    codeshareStatus = codeshareStatus,
    isCargo = isCargo,
)

private fun FlightDetailLeg.toDisplayModel(): FlightDetailLegDisplayModel = FlightDetailLegDisplayModel(
    iata = iata,
    airport = airportName.orEmpty(),
    city = city.orEmpty(),
    time = scheduled.orEmpty(),
    revisedTime = revised?.takeIf { it.isNotBlank() && it != scheduled },
    terminal = terminal?.takeIf { it.isNotBlank() }.orEmpty(),
    gate = gate?.takeIf { it.isNotBlank() }.orEmpty(),
    latitude = latitude,
    longitude = longitude,
)

private fun FlightStatus.toDisplayModel(): FlightStatusDisplayModel = when (this) {
    FlightStatus.Scheduled -> FlightStatusDisplayModel.Scheduled
    FlightStatus.Departed -> FlightStatusDisplayModel.Departed
    FlightStatus.Arrived -> FlightStatusDisplayModel.Arrived
    FlightStatus.Delayed -> FlightStatusDisplayModel.Delayed
    FlightStatus.Cancelled -> FlightStatusDisplayModel.Cancelled
    FlightStatus.Diverted -> FlightStatusDisplayModel.Diverted
    FlightStatus.Unknown -> FlightStatusDisplayModel.Unknown
}

private fun String?.toShortModel(): String = orEmpty().substringBefore(" (")
