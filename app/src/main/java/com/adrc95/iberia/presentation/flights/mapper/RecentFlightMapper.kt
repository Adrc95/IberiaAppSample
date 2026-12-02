package com.adrc95.iberia.presentation.flights.mapper

import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.model.RecentFlight
import java.time.LocalDate

fun FlightDetail.toRecentFlight(
    date: LocalDate,
    queriedAt: Long,
): RecentFlight = RecentFlight(
    number = number,
    date = date,
    airline = airline,
    aircraftModel = aircraftModel,
    originIata = departure.iata,
    originCity = departure.city,
    destinationIata = arrival.iata,
    destinationCity = arrival.city,
    departureTime = departure.scheduled,
    queriedAt = queriedAt,
)
