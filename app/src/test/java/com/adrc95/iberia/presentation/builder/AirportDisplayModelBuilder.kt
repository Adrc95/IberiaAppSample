package com.adrc95.iberia.presentation.builder

import com.adrc95.iberia.presentation.core.model.AirportDisplayModel

class AirportDisplayModelBuilder {
    var iata: String = "MAD"
    var name: String = "Barajas"
    var city: String = "Madrid"
    var country: String = "España"

    fun withIata(iata: String) = apply { this.iata = iata }

    fun withName(name: String) = apply { this.name = name }

    fun withCity(city: String) = apply { this.city = city }

    fun withCountry(country: String) = apply { this.country = country }

    fun build() = AirportDisplayModel(
        iata = iata,
        name = name,
        city = city,
        country = country,
    )
}

fun airportDisplay(block: AirportDisplayModelBuilder.() -> Unit = {}): AirportDisplayModel =
    AirportDisplayModelBuilder().apply(block).build()
