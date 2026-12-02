package com.adrc95.iberia.framework.network.builder

import com.adrc95.iberia.framework.network.dto.AirportDto

class AirportDtoBuilder {
    var iata: String = "MAD"
    var icao: String = "LEMD"
    var name: String = "Adolfo Suárez Madrid-Barajas"
    var shortName: String? = "Madrid"
    var municipalityName: String? = "Madrid"
    var countryCode: String? = "ES"

    fun withIata(iata: String) = apply { this.iata = iata }

    fun withIcao(icao: String) = apply { this.icao = icao }

    fun withName(name: String) = apply { this.name = name }

    fun withShortName(shortName: String?) = apply { this.shortName = shortName }

    fun withMunicipalityName(municipalityName: String?) = apply { this.municipalityName = municipalityName }

    fun withCountryCode(countryCode: String?) = apply { this.countryCode = countryCode }

    fun build() = AirportDto(
        icao = icao,
        iata = iata,
        name = name,
        shortName = shortName,
        municipalityName = municipalityName,
        countryCode = countryCode,
    )
}

fun airportDto(block: AirportDtoBuilder.() -> Unit = {}): AirportDto = AirportDtoBuilder().apply(block).build()
