package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.domain.model.FlightLeg
import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.presentation.core.util.shortDate
import com.adrc95.iberia.presentation.core.util.weekdayShort
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel
import java.time.LocalDate

fun Flight.toDisplayModel(): FlightDisplayModel = FlightDisplayModel(
    number = number,
    callSign = callSign,
    airline = airline,
    aircraft = aircraft,
    registration = registration,
    status = status.toDisplayModel(),
    departure = departure.toDisplayModel(),
    arrival = arrival.toDisplayModel(),
    durationMinutes = durationMinutes,
)

fun LocalDate.toDateLabel(): String = shortDate() + " \u00b7 " + weekdayShort()

private fun FlightLeg.toDisplayModel(): FlightLegDisplayModel = FlightLegDisplayModel(
    airportIata = airportIata,
    time = time,
    terminal = terminal?.takeIf { it.isNotBlank() },
    gate = gate?.takeIf { it.isNotBlank() },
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
