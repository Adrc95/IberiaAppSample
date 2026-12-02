package com.adrc95.iberia.domain.builder

import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.domain.model.FlightLeg
import com.adrc95.iberia.domain.model.FlightStatus

class FlightLegBuilder {
    var airportIata: String = "MAD"
    var airportName: String = "Barajas"
    var time: String = "20:40"
    var terminal: String? = "4"
    var gate: String? = "J50"

    fun withAirportIata(airportIata: String) = apply { this.airportIata = airportIata }

    fun withAirportName(airportName: String) = apply { this.airportName = airportName }

    fun withTime(time: String) = apply { this.time = time }

    fun withTerminal(terminal: String?) = apply { this.terminal = terminal }

    fun withGate(gate: String?) = apply { this.gate = gate }

    fun build() = FlightLeg(
        airportIata = airportIata,
        airportName = airportName,
        time = time,
        terminal = terminal,
        gate = gate,
    )
}

fun flightLeg(block: FlightLegBuilder.() -> Unit = {}): FlightLeg = FlightLegBuilder().apply(block).build()

class FlightBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var airline: String = "Iberia"
    var aircraft: String? = "Airbus A320"
    var registration: String? = "EC-MXY"
    var status: FlightStatus = FlightStatus.Scheduled
    var durationMinutes: Int? = 65
    var departure: FlightLeg = flightLeg()
    var arrival: FlightLeg = flightLeg {
        withAirportIata("AGP")
        withAirportName("Costa del Sol")
        withTime("21:55")
    }

    fun withNumber(number: String) = apply { this.number = number }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraft(aircraft: String?) = apply { this.aircraft = aircraft }

    fun withRegistration(registration: String?) = apply { this.registration = registration }

    fun withStatus(status: FlightStatus) = apply { this.status = status }

    fun withDurationMinutes(durationMinutes: Int?) = apply { this.durationMinutes = durationMinutes }

    fun withDeparture(departure: FlightLeg) = apply { this.departure = departure }

    fun withArrival(arrival: FlightLeg) = apply { this.arrival = arrival }

    fun build() = Flight(
        number = number,
        callSign = callSign,
        airline = airline,
        aircraft = aircraft,
        registration = registration,
        status = status,
        durationMinutes = durationMinutes,
        departure = departure,
        arrival = arrival,
    )
}

fun flight(block: FlightBuilder.() -> Unit = {}): Flight = FlightBuilder().apply(block).build()
