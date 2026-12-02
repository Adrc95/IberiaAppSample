package com.adrc95.iberia.domain.builder

import com.adrc95.iberia.domain.model.Airport

class AirportBuilder {
    var iata: String = "MAD"
    var icao: String = "LEMD"
    var name: String = "Barajas"
    var city: String = "Madrid"
    var countryCode: String = "ES"

    fun withIata(iata: String) = apply { this.iata = iata }

    fun withIcao(icao: String) = apply { this.icao = icao }

    fun withName(name: String) = apply { this.name = name }

    fun withCity(city: String) = apply { this.city = city }

    fun withCountryCode(countryCode: String) = apply { this.countryCode = countryCode }

    fun build() = Airport(
        iata = iata,
        icao = icao,
        name = name,
        city = city,
        countryCode = countryCode,
    )
}

fun airport(block: AirportBuilder.() -> Unit = {}): Airport = AirportBuilder().apply(block).build()
