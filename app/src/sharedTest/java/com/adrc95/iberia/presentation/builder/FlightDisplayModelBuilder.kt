package com.adrc95.iberia.presentation.builder

import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel

class FlightLegDisplayModelBuilder {
    var airportIata: String = "MAD"
    var time: String = "11:00"
    var terminal: String? = "4"
    var gate: String? = "J50"

    fun withAirportIata(airportIata: String) = apply { this.airportIata = airportIata }

    fun withTime(time: String) = apply { this.time = time }

    fun withTerminal(terminal: String?) = apply { this.terminal = terminal }

    fun withGate(gate: String?) = apply { this.gate = gate }

    fun build() = FlightLegDisplayModel(
        airportIata = airportIata,
        time = time,
        terminal = terminal,
        gate = gate,
    )
}

fun flightLegDisplay(block: FlightLegDisplayModelBuilder.() -> Unit = {}): FlightLegDisplayModel =
    FlightLegDisplayModelBuilder().apply(block).build()

class FlightDisplayModelBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var airline: String = "Iberia"
    var aircraft: String? = "Airbus A320"
    var registration: String? = "EC-MXY"
    var status: FlightStatusDisplayModel = FlightStatusDisplayModel.Scheduled
    var departure: FlightLegDisplayModel = flightLegDisplay()
    var arrival: FlightLegDisplayModel = flightLegDisplay {
        withAirportIata("AGP")
        withTime("12:15")
        withTerminal("1")
        withGate(null)
    }
    var durationMinutes: Int? = 75

    fun withNumber(number: String) = apply { this.number = number }

    fun withCallSign(callSign: String?) = apply { this.callSign = callSign }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraft(aircraft: String?) = apply { this.aircraft = aircraft }

    fun withRegistration(registration: String?) = apply { this.registration = registration }

    fun withStatus(status: FlightStatusDisplayModel) = apply { this.status = status }

    fun withDeparture(departure: FlightLegDisplayModel) = apply { this.departure = departure }

    fun withArrival(arrival: FlightLegDisplayModel) = apply { this.arrival = arrival }

    fun withDurationMinutes(durationMinutes: Int?) = apply { this.durationMinutes = durationMinutes }

    fun build() = FlightDisplayModel(
        number = number,
        callSign = callSign,
        airline = airline,
        aircraft = aircraft,
        registration = registration,
        status = status,
        departure = departure,
        arrival = arrival,
        durationMinutes = durationMinutes,
    )
}

fun flightDisplay(block: FlightDisplayModelBuilder.() -> Unit = {}): FlightDisplayModel =
    FlightDisplayModelBuilder().apply(block).build()
