package com.adrc95.iberia.framework.network.dto

import com.adrc95.iberia.framework.network.NetworkConstants
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FlightDetailDto(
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
    val aircraft: AircraftDetailDto?,
    @SerialName(NetworkConstants.FIELD_AIRLINE)
    val airline: AirlineDto?,
    @SerialName(NetworkConstants.FIELD_DEPARTURE)
    val departure: FlightDetailLegDto?,
    @SerialName(NetworkConstants.FIELD_ARRIVAL)
    val arrival: FlightDetailLegDto?,
    @SerialName(NetworkConstants.FIELD_GREAT_CIRCLE_DISTANCE)
    val greatCircleDistance: DistanceDto?,
    @SerialName(NetworkConstants.FIELD_LAST_UPDATED_UTC)
    val lastUpdatedUtc: String?,
)

@Serializable
data class FlightDetailLegDto(
    @SerialName(NetworkConstants.FIELD_AIRPORT)
    val airport: AirportDetailDto?,
    @SerialName(NetworkConstants.FIELD_SCHEDULED_TIME)
    val scheduledTime: TimeDto?,
    @SerialName(NetworkConstants.FIELD_REVISED_TIME)
    val revisedTime: TimeDto?,
    @SerialName(NetworkConstants.FIELD_PREDICTED_TIME)
    val predictedTime: TimeDto?,
    @SerialName(NetworkConstants.FIELD_TERMINAL)
    val terminal: String?,
    @SerialName(NetworkConstants.FIELD_GATE)
    val gate: String?,
    @SerialName(NetworkConstants.FIELD_CHECK_IN_DESK)
    val checkInDesk: String?,
)

@Serializable
data class AirportDetailDto(
    @SerialName(NetworkConstants.FIELD_IATA)
    val iata: String?,
    @SerialName(NetworkConstants.FIELD_SHORT_NAME)
    val shortName: String?,
    @SerialName(NetworkConstants.FIELD_NAME)
    val name: String?,
    @SerialName(NetworkConstants.FIELD_MUNICIPALITY_NAME)
    val municipalityName: String?,
    @SerialName(NetworkConstants.FIELD_LOCATION)
    val location: CoordinatesDto?,
)

@Serializable
data class CoordinatesDto(
    @SerialName(NetworkConstants.FIELD_LAT)
    val lat: Double,
    @SerialName(NetworkConstants.FIELD_LON)
    val lon: Double,
)

@Serializable
data class DistanceDto(
    @SerialName(NetworkConstants.FIELD_KM)
    val km: Double,
    @SerialName(NetworkConstants.FIELD_NM)
    val nm: Double,
)

@Serializable
data class AircraftDetailDto(
    @SerialName(NetworkConstants.FIELD_REG)
    val reg: String?,
    @SerialName(NetworkConstants.FIELD_MODE_S)
    val modeS: String?,
    @SerialName(NetworkConstants.FIELD_MODEL)
    val model: String?,
    @SerialName(NetworkConstants.FIELD_IMAGE)
    val image: AircraftImageDto?,
)

@Serializable
data class AircraftImageDto(
    @SerialName(NetworkConstants.FIELD_URL)
    val url: String?,
    @SerialName(NetworkConstants.FIELD_AUTHOR)
    val author: String?,
)
