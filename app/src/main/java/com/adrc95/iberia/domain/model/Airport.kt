package com.adrc95.iberia.domain.model

data class Airport(
    val iata: String,
    val icao: String,
    val name: String,
    val city: String,
    val countryCode: String,
)
