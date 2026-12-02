package com.adrc95.iberia.domain.model

import java.time.LocalDate

data class FlightSearchCriteria(
    val origin: SavedAirport?,
    val destination: SavedAirport?,
    val date: LocalDate?,
) {
    val isIncomplete: Boolean
        get() = origin == null || destination == null || date == null
}
