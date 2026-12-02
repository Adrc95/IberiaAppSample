package com.adrc95.iberia.domain.model

import java.time.LocalDate

data class RecentFlight(
    val number: String,
    val date: LocalDate,
    val airline: String,
    val aircraftModel: String?,
    val originIata: String,
    val originCity: String?,
    val destinationIata: String,
    val destinationCity: String?,
    val departureTime: String?,
    val queriedAt: Long,
)
