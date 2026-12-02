package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.domain.model.FlightLeg
import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_ARRIVED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_BOARDING
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_CANCELLED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_CHECK_IN
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_DELAYED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_DEPARTED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_DIVERTED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_EXPECTED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_GATE_CLOSED
import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_STATUS_SCHEDULED
import com.adrc95.iberia.framework.network.dto.FlightDto
import com.adrc95.iberia.framework.network.dto.FlightLegDto
import java.time.Duration
import java.time.OffsetDateTime

fun FlightDto.toDomainOrNull(originIata: String): Flight? {
    val departureLeg = departure ?: return null
    val arrivalLeg = arrival ?: return null
    val arrivalAirport = arrivalLeg.airport ?: return null
    val arrivalIata = arrivalAirport.iata?.takeIf { it.isNotBlank() } ?: return null
    return Flight(
        number = number,
        callSign = callSign,
        airline = airline?.name.orEmpty(),
        aircraft = aircraft?.model,
        registration = aircraft?.reg,
        status = status.toFlightStatus(),
        durationMinutes = durationMinutes(departureLeg, arrivalLeg),
        departure = departureLeg.toDomain(originIata),
        arrival =
        FlightLeg(
            airportIata = arrivalIata,
            airportName = arrivalAirport.name.orEmpty(),
            time =
            arrivalLeg.scheduledTime
                ?.local
                ?.timeOrEmpty()
                .orEmpty(),
            terminal = arrivalLeg.terminal,
            gate = arrivalLeg.gate,
        ),
    )
}

private fun FlightLegDto.toDomain(originIata: String): FlightLeg = FlightLeg(
    airportIata = airport?.iata.orEmpty().ifBlank { originIata },
    airportName = airport?.name.orEmpty(),
    time = scheduledTime?.local?.timeOrEmpty().orEmpty(),
    terminal = terminal,
    gate = gate,
)

private fun durationMinutes(
    departure: FlightLegDto,
    arrival: FlightLegDto,
): Int? {
    val from = departure.scheduledTime?.utc?.toInstantOrNull() ?: return null
    val to = arrival.scheduledTime?.utc?.toInstantOrNull() ?: return null
    return Duration
        .between(from, to)
        .toMinutes()
        .toInt()
        .takeIf { it > 0 }
}

private fun String.toInstantOrNull() = runCatching {
    OffsetDateTime.parse(replace(" ", "T")).toInstant()
}.getOrNull()

private fun String.timeOrEmpty(): String = if (length >= 16) substring(11, 16) else ""

private fun String.toFlightStatus(): FlightStatus = when (this) {
    FLIGHT_STATUS_SCHEDULED,
    FLIGHT_STATUS_EXPECTED,
    FLIGHT_STATUS_CHECK_IN,
    FLIGHT_STATUS_BOARDING,
    FLIGHT_STATUS_GATE_CLOSED,
    -> FlightStatus.Scheduled
    FLIGHT_STATUS_DEPARTED -> FlightStatus.Departed
    FLIGHT_STATUS_ARRIVED -> FlightStatus.Arrived
    FLIGHT_STATUS_DELAYED -> FlightStatus.Delayed
    FLIGHT_STATUS_CANCELLED -> FlightStatus.Cancelled
    FLIGHT_STATUS_DIVERTED -> FlightStatus.Diverted
    else -> FlightStatus.Unknown
}
