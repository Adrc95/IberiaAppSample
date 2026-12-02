package com.adrc95.iberia.framework.network.dto

import com.adrc95.iberia.framework.network.NetworkConstants
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AirportSearchResponseDto(
    @SerialName(NetworkConstants.FIELD_COUNT)
    val count: Int,
    @SerialName(NetworkConstants.FIELD_ITEMS)
    val items: List<AirportDto>,
)

@Serializable
data class AirportDto(
    @SerialName(NetworkConstants.FIELD_ICAO)
    val icao: String,
    @SerialName(NetworkConstants.FIELD_IATA)
    val iata: String,
    @SerialName(NetworkConstants.FIELD_NAME)
    val name: String,
    @SerialName(NetworkConstants.FIELD_SHORT_NAME)
    val shortName: String?,
    @SerialName(NetworkConstants.FIELD_MUNICIPALITY_NAME)
    val municipalityName: String?,
    @SerialName(NetworkConstants.FIELD_COUNTRY_CODE)
    val countryCode: String?,
)
