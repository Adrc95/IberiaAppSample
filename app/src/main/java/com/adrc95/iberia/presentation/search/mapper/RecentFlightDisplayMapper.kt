package com.adrc95.iberia.presentation.search.mapper

import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.presentation.core.util.dayMonthLong
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel

fun RecentFlight.toDisplayModel(): RecentFlightDisplayModel = RecentFlightDisplayModel(
    number = number,
    date = date,
    route = listOf(
        originCity?.takeIf { it.isNotBlank() }?.let { "$it ($originIata)" } ?: originIata,
        destinationCity?.takeIf { it.isNotBlank() }?.let { "$it ($destinationIata)" } ?: destinationIata,
    ).joinToString(" \u2192 "),
    schedule = listOfNotNull(
        date.dayMonthLong(),
        departureTime?.takeIf { it.isNotBlank() },
    ).joinToString(" \u00b7 "),
    aircraftModel = aircraftModel.orEmpty().substringBefore(" ("),
)
