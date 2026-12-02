package com.adrc95.iberia.framework.network.mapper

import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.framework.network.dto.AirportDto

fun AirportDto.toDomain(): Airport = Airport(
    iata = iata,
    icao = icao,
    name =
    (shortName ?: name)
        .trim()
        .trim('-', '–', '—', '·', ' ')
        .ifBlank { name.trim() },
    city = municipalityName.orEmpty(),
    countryCode = countryCode.orEmpty(),
)
