package com.adrc95.iberia.domain.builder

import com.adrc95.iberia.domain.model.RecentFlight
import java.time.Instant
import java.time.LocalDate

class RecentFlightBuilder {
    var number: String = "IB 3137"
    var date: LocalDate = OUTBOUND
    var airline: String = "Iberia"
    var aircraftModel: String? = "Airbus A320"
    var originIata: String = MADRID.iata
    var originCity: String? = MADRID.city
    var destinationIata: String = MALAGA.iata
    var destinationCity: String? = MALAGA.city
    var departureTime: String? = "20:40"
    var queriedAt: Long = Instant.parse("2026-12-02T10:00:00Z").toEpochMilli()

    fun withNumber(number: String) = apply { this.number = number }

    fun withDate(date: LocalDate) = apply { this.date = date }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraftModel(aircraftModel: String?) = apply { this.aircraftModel = aircraftModel }

    fun withOriginIata(originIata: String) = apply { this.originIata = originIata }

    fun withOriginCity(originCity: String?) = apply { this.originCity = originCity }

    fun withDestinationIata(destinationIata: String) = apply { this.destinationIata = destinationIata }

    fun withDestinationCity(destinationCity: String?) = apply { this.destinationCity = destinationCity }

    fun withDepartureTime(departureTime: String?) = apply { this.departureTime = departureTime }

    fun withQueriedAt(queriedAt: Long) = apply { this.queriedAt = queriedAt }

    fun build() = RecentFlight(
        number = number,
        date = date,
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

fun recentFlight(block: RecentFlightBuilder.() -> Unit = {}): RecentFlight = RecentFlightBuilder().apply(block).build()
