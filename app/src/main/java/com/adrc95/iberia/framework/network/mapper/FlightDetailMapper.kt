package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.model.FlightDetailLeg
import com.adrc95.iberia.domain.model.FlightStatus
import com.adrc95.iberia.framework.network.dto.FlightDetailDto
import com.adrc95.iberia.framework.network.dto.FlightDetailLegDto

fun FlightDetailDto.toDomain(): FlightDetail? {
    val departureLeg = departure ?: return null
    val arrivalLeg = arrival ?: return null
    return FlightDetail(
        number = number,
        callSign = callSign,
        airline = airline?.name.orEmpty(),
        aircraftModel = aircraft?.model,
        registration = aircraft?.reg,
        modeS = aircraft?.modeS,
        photoUrl = aircraft?.image?.url,
        photoAuthor = aircraft?.image?.author,
        status = status.toDetailStatus(),
        isCargo = isCargo,
        codeshareStatus = codeshareStatus,
        departure = departureLeg.toDomain(),
        arrival = arrivalLeg.toDomain(),
        distanceKm = greatCircleDistance?.km?.toInt(),
        distanceNm = greatCircleDistance?.nm?.toInt(),
    )
}

private fun FlightDetailLegDto.toDomain(): FlightDetailLeg = FlightDetailLeg(
    iata = airport?.iata.orEmpty(),
    airportName = airport?.let { it.shortName?.cleanAirportName() ?: it.name },
    city = airport?.municipalityName,
    scheduled = scheduledTime?.local?.clockOrNull(),
    revised = revisedTime?.local?.clockOrNull(),
    predicted = predictedTime?.local?.clockOrNull(),
    terminal = terminal,
    gate = gate,
    checkInDesk = checkInDesk,
    latitude = airport?.location?.lat,
    longitude = airport?.location?.lon,
)

private fun String.cleanAirportName(): String = trim().trim('-', '–', '—', '·', ' ')

private fun String.clockOrNull(): String? = if (length >= 16) substring(11, 16) else null

private fun String.toDetailStatus(): FlightStatus = when (this) {
    "Scheduled", "Expected", "CheckIn", "Boarding", "GateClosed" -> FlightStatus.Scheduled
    "Departed" -> FlightStatus.Departed
    "Arrived" -> FlightStatus.Arrived
    "Delayed" -> FlightStatus.Delayed
    "Cancelled" -> FlightStatus.Cancelled
    "Diverted" -> FlightStatus.Diverted
    else -> FlightStatus.Unknown
}
