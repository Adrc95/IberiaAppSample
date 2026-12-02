package com.adrc95.iberia.framework.network.builder

import com.adrc95.iberia.framework.network.dto.AircraftDto
import com.adrc95.iberia.framework.network.dto.AirlineDto
import com.adrc95.iberia.framework.network.dto.AirportRefDto
import com.adrc95.iberia.framework.network.dto.FlightDto
import com.adrc95.iberia.framework.network.dto.FlightLegDto
import com.adrc95.iberia.framework.network.dto.TimeDto

class TimeDtoBuilder {
    var utc: String = "2026-12-03 10:00Z"
    var local: String = "2026-12-03 11:00+01:00"

    fun withUtc(utc: String) = apply { this.utc = utc }

    fun withLocal(local: String) = apply { this.local = local }

    fun build() = TimeDto(utc = utc, local = local)
}

fun timeDto(block: TimeDtoBuilder.() -> Unit = {}): TimeDto = TimeDtoBuilder().apply(block).build()

class AirportRefDtoBuilder {
    var iata: String? = "AGP"
    var name: String? = "Málaga"

    fun withIata(iata: String?) = apply { this.iata = iata }

    fun withName(name: String?) = apply { this.name = name }

    fun build() = AirportRefDto(iata = iata, name = name)
}

fun airportRefDto(block: AirportRefDtoBuilder.() -> Unit = {}): AirportRefDto = AirportRefDtoBuilder().apply(block).build()

class AircraftDtoBuilder {
    var reg: String? = "EC-MXY"
    var model: String? = "Airbus A320"

    fun withReg(reg: String?) = apply { this.reg = reg }

    fun withModel(model: String?) = apply { this.model = model }

    fun build() = AircraftDto(reg = reg, model = model)
}

fun aircraftDto(block: AircraftDtoBuilder.() -> Unit = {}): AircraftDto = AircraftDtoBuilder().apply(block).build()

class AirlineDtoBuilder {
    var name: String = "Iberia"
    var iata: String? = "IB"
    var icao: String? = "IBE"

    fun withName(name: String) = apply { this.name = name }

    fun withIata(iata: String?) = apply { this.iata = iata }

    fun withIcao(icao: String?) = apply { this.icao = icao }

    fun build() = AirlineDto(name = name, iata = iata, icao = icao)
}

fun airlineDto(block: AirlineDtoBuilder.() -> Unit = {}): AirlineDto = AirlineDtoBuilder().apply(block).build()

class FlightLegDtoBuilder {
    var scheduledTime: TimeDto? = timeDto()
    var revisedTime: TimeDto? = null
    var terminal: String? = "4"
    var gate: String? = "J50"
    var airport: AirportRefDto? = airportRefDto()

    fun withScheduledTime(scheduledTime: TimeDto?) = apply { this.scheduledTime = scheduledTime }

    fun withRevisedTime(revisedTime: TimeDto?) = apply { this.revisedTime = revisedTime }

    fun withTerminal(terminal: String?) = apply { this.terminal = terminal }

    fun withGate(gate: String?) = apply { this.gate = gate }

    fun withAirport(airport: AirportRefDto?) = apply { this.airport = airport }

    fun build() = FlightLegDto(
        scheduledTime = scheduledTime,
        revisedTime = revisedTime,
        terminal = terminal,
        gate = gate,
        airport = airport,
    )
}

fun flightLegDto(block: FlightLegDtoBuilder.() -> Unit = {}): FlightLegDto = FlightLegDtoBuilder().apply(block).build()

class FlightDtoBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var status: String = "Scheduled"
    var codeshareStatus: String? = "IsOperator"
    var isCargo: Boolean = false
    var aircraft: AircraftDto? = aircraftDto()
    var airline: AirlineDto? = airlineDto()
    var departure: FlightLegDto? = flightLegDto { withAirport(null) }
    var arrival: FlightLegDto? = flightLegDto {
        withScheduledTime(
            timeDto {
                withUtc("2026-12-03 11:15Z")
                withLocal("2026-12-03 12:15+01:00")
            },
        )
    }

    fun withNumber(number: String) = apply { this.number = number }

    fun withCallSign(callSign: String?) = apply { this.callSign = callSign }

    fun withStatus(status: String) = apply { this.status = status }

    fun withCodeshareStatus(codeshareStatus: String?) = apply { this.codeshareStatus = codeshareStatus }

    fun withIsCargo(isCargo: Boolean) = apply { this.isCargo = isCargo }

    fun withAircraft(aircraft: AircraftDto?) = apply { this.aircraft = aircraft }

    fun withAirline(airline: AirlineDto?) = apply { this.airline = airline }

    fun withDeparture(departure: FlightLegDto?) = apply { this.departure = departure }

    fun withArrival(arrival: FlightLegDto?) = apply { this.arrival = arrival }

    fun build() = FlightDto(
        number = number,
        callSign = callSign,
        status = status,
        codeshareStatus = codeshareStatus,
        isCargo = isCargo,
        aircraft = aircraft,
        airline = airline,
        departure = departure,
        arrival = arrival,
    )
}

fun flightDto(block: FlightDtoBuilder.() -> Unit = {}): FlightDto = FlightDtoBuilder().apply(block).build()
