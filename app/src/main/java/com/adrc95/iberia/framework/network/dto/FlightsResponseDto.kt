package com.adrc95.iberia.framework.network.dto

import com.adrc95.iberia.framework.network.NetworkConstants
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlightsResponseDto(
    @SerialName(NetworkConstants.FIELD_DEPARTURES)
    val departures: List<FlightDto>?,
)

@Serializable
data class FlightDto(
    @SerialName(NetworkConstants.FIELD_NUMBER)
    val number: String,
    @SerialName(NetworkConstants.FIELD_CALL_SIGN)
    val callSign: String?,
    @SerialName(NetworkConstants.FIELD_STATUS)
    val status: String,
    @SerialName(NetworkConstants.FIELD_CODESHARE_STATUS)
    val codeshareStatus: String?,
    @SerialName(NetworkConstants.FIELD_IS_CARGO)
    val isCargo: Boolean,
    @SerialName(NetworkConstants.FIELD_AIRCRAFT)
    val aircraft: AircraftDto?,
    @SerialName(NetworkConstants.FIELD_AIRLINE)
    val airline: AirlineDto?,
    @SerialName(NetworkConstants.FIELD_DEPARTURE)
    val departure: FlightLegDto?,
    @SerialName(NetworkConstants.FIELD_ARRIVAL)
    val arrival: FlightLegDto?,
)

@Serializable
data class FlightLegDto(
    @SerialName(NetworkConstants.FIELD_SCHEDULED_TIME)
    val scheduledTime: TimeDto?,
    @SerialName(NetworkConstants.FIELD_REVISED_TIME)
    val revisedTime: TimeDto?,
    @SerialName(NetworkConstants.FIELD_TERMINAL)
    val terminal: String?,
    @SerialName(NetworkConstants.FIELD_GATE)
    val gate: String?,
    @SerialName(NetworkConstants.FIELD_AIRPORT)
    val airport: AirportRefDto?,
)

@Serializable
data class TimeDto(
    @SerialName(NetworkConstants.FIELD_UTC)
    val utc: String,
    @SerialName(NetworkConstants.FIELD_LOCAL)
    val local: String,
)

@Serializable
data class AircraftDto(
    @SerialName(NetworkConstants.FIELD_REG)
    val reg: String?,
    @SerialName(NetworkConstants.FIELD_MODEL)
    val model: String?,
)

@Serializable
data class AirlineDto(
    @SerialName(NetworkConstants.FIELD_NAME)
    val name: String,
    @SerialName(NetworkConstants.FIELD_IATA)
    val iata: String?,
    @SerialName(NetworkConstants.FIELD_ICAO)
    val icao: String?,
)

@Serializable
data class AirportRefDto(
    @SerialName(NetworkConstants.FIELD_IATA)
    val iata: String?,
    @SerialName(NetworkConstants.FIELD_NAME)
    val name: String?,
)
