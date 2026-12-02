package com.adrc95.iberia.framework.database.mapper

import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.framework.database.entity.RecentFlightEntity
import java.time.LocalDate

fun RecentFlightEntity.toDomain(): RecentFlight = RecentFlight(
    number = number,
    date = LocalDate.parse(flightDate),
    airline = airline,
    aircraftModel = aircraftModel,
    originIata = originIata,
    originCity = originCity,
    destinationIata = destinationIata,
    destinationCity = destinationCity,
    departureTime = departureTime,
    queriedAt = queriedAt,
)

fun RecentFlight.toEntity(): RecentFlightEntity = RecentFlightEntity(
    number = number,
    flightDate = date.toString(),
    airline = airline,
    aircraftModel = aircraftModel,
    originIata = originIata,
    originCity = originCity,
    destinationIata = destinationIata,
    destinationCity = destinationCity,
    departureTime = departureTime,
    queriedAt = queriedAt,
)
