package com.adrc95.iberia.presentation.core.mapper

import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.domain.model.SavedAirport
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import java.util.Locale

fun Airport.toDisplayModel(): AirportDisplayModel = AirportDisplayModel(
    iata = iata,
    name = name,
    city = city,
    country = countryName(countryCode),
)

fun SavedAirport.toDisplayModel(): AirportDisplayModel = AirportDisplayModel(
    iata = iata,
    name = name,
    city = city,
    country = country,
)

private fun countryName(countryCode: String): String {
    if (countryCode.isBlank()) return ""

    return Locale("", countryCode)
        .displayCountry
        .ifBlank { countryCode }
}
