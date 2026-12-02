package com.adrc95.iberia.framework.database.builder

import com.adrc95.iberia.framework.database.entity.RecentFlightEntity

class RecentFlightEntityBuilder {
    var number: String = "IB 3137"
    var flightDate: String = "2026-12-03"
    var airline: String = "Iberia"
    var aircraftModel: String? = "Airbus A320"
    var originIata: String = "MAD"
    var originCity: String? = "Madrid"
    var destinationIata: String = "AGP"
    var destinationCity: String? = "Málaga"
    var departureTime: String? = "20:40"
    var queriedAt: Long = 1_765_000_000_000

    fun withNumber(number: String) = apply { this.number = number }

    fun withFlightDate(flightDate: String) = apply { this.flightDate = flightDate }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraftModel(aircraftModel: String?) = apply { this.aircraftModel = aircraftModel }

    fun withOriginIata(originIata: String) = apply { this.originIata = originIata }

    fun withOriginCity(originCity: String?) = apply { this.originCity = originCity }

    fun withDestinationIata(destinationIata: String) = apply { this.destinationIata = destinationIata }

    fun withDestinationCity(destinationCity: String?) = apply { this.destinationCity = destinationCity }

    fun withDepartureTime(departureTime: String?) = apply { this.departureTime = departureTime }

    fun withQueriedAt(queriedAt: Long) = apply { this.queriedAt = queriedAt }

    fun build() = RecentFlightEntity(
        number = number,
        flightDate = flightDate,
        airline = airline,
        aircraftModel = aircraftModel,
        originIata = originIata,
        originCity = originCity,
        destinationIata = destinationIata,
        destinationCity = destinationCity,
        departureTime = departureTime,
        queriedAt = queriedAt,
    )
}

fun recentFlightEntity(block: RecentFlightEntityBuilder.() -> Unit = {}): RecentFlightEntity =
    RecentFlightEntityBuilder().apply(block).build()
