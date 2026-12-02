package com.adrc95.iberia.framework.network.builder

import com.adrc95.iberia.framework.network.dto.AircraftDetailDto
import com.adrc95.iberia.framework.network.dto.AircraftImageDto
import com.adrc95.iberia.framework.network.dto.AirlineDto
import com.adrc95.iberia.framework.network.dto.AirportDetailDto
import com.adrc95.iberia.framework.network.dto.CoordinatesDto
import com.adrc95.iberia.framework.network.dto.DistanceDto
import com.adrc95.iberia.framework.network.dto.FlightDetailDto
import com.adrc95.iberia.framework.network.dto.FlightDetailLegDto
import com.adrc95.iberia.framework.network.dto.TimeDto

class CoordinatesDtoBuilder {
    var lat: Double = 40.4722
    var lon: Double = -3.5608

    fun withLat(lat: Double) = apply { this.lat = lat }

    fun withLon(lon: Double) = apply { this.lon = lon }

    fun build() = CoordinatesDto(lat = lat, lon = lon)
}

fun coordinatesDto(block: CoordinatesDtoBuilder.() -> Unit = {}): CoordinatesDto = CoordinatesDtoBuilder().apply(block).build()

class DistanceDtoBuilder {
    var km: Double = 431.4
    var nm: Double = 233.2

    fun withKm(km: Double) = apply { this.km = km }

    fun withNm(nm: Double) = apply { this.nm = nm }

    fun build() = DistanceDto(km = km, nm = nm)
}

fun distanceDto(block: DistanceDtoBuilder.() -> Unit = {}): DistanceDto = DistanceDtoBuilder().apply(block).build()

class AircraftImageDtoBuilder {
    var url: String? = "https://example.com/plane.jpg"
    var author: String? = "Autor"

    fun withUrl(url: String?) = apply { this.url = url }

    fun withAuthor(author: String?) = apply { this.author = author }

    fun build() = AircraftImageDto(url = url, author = author)
}

fun aircraftImageDto(block: AircraftImageDtoBuilder.() -> Unit = {}): AircraftImageDto = AircraftImageDtoBuilder().apply(block).build()

class AircraftDetailDtoBuilder {
    var reg: String? = "EC-MXY"
    var modeS: String? = "345678"
    var model: String? = "Airbus A320"
    var image: AircraftImageDto? = aircraftImageDto()

    fun withReg(reg: String?) = apply { this.reg = reg }

    fun withModeS(modeS: String?) = apply { this.modeS = modeS }

    fun withModel(model: String?) = apply { this.model = model }

    fun withImage(image: AircraftImageDto?) = apply { this.image = image }

    fun build() = AircraftDetailDto(reg = reg, modeS = modeS, model = model, image = image)
}

fun aircraftDetailDto(block: AircraftDetailDtoBuilder.() -> Unit = {}): AircraftDetailDto = AircraftDetailDtoBuilder().apply(block).build()

class AirportDetailDtoBuilder {
    var iata: String? = "MAD"
    var shortName: String? = "Barajas"
    var name: String? = "Adolfo Suárez Madrid-Barajas"
    var municipalityName: String? = "Madrid"
    var location: CoordinatesDto? = coordinatesDto()

    fun withIata(iata: String?) = apply { this.iata = iata }

    fun withShortName(shortName: String?) = apply { this.shortName = shortName }

    fun withName(name: String?) = apply { this.name = name }

    fun withMunicipalityName(municipalityName: String?) = apply { this.municipalityName = municipalityName }

    fun withLocation(location: CoordinatesDto?) = apply { this.location = location }

    fun build() = AirportDetailDto(
        iata = iata,
        shortName = shortName,
        name = name,
        municipalityName = municipalityName,
        location = location,
    )
}

fun airportDetailDto(block: AirportDetailDtoBuilder.() -> Unit = {}): AirportDetailDto = AirportDetailDtoBuilder().apply(block).build()

class FlightDetailLegDtoBuilder {
    var airport: AirportDetailDto? = airportDetailDto()
    var scheduledTime: TimeDto? = TimeDto(utc = "2026-12-03 10:00Z", local = "2026-12-03 11:00+01:00")
    var revisedTime: TimeDto? = null
    var predictedTime: TimeDto? = null
    var terminal: String? = "4"
    var gate: String? = "J50"
    var checkInDesk: String? = "Mostrador 210"

    fun withAirport(airport: AirportDetailDto?) = apply { this.airport = airport }

    fun withScheduledTime(scheduledTime: TimeDto?) = apply { this.scheduledTime = scheduledTime }

    fun withRevisedTime(revisedTime: TimeDto?) = apply { this.revisedTime = revisedTime }

    fun withPredictedTime(predictedTime: TimeDto?) = apply { this.predictedTime = predictedTime }

    fun withTerminal(terminal: String?) = apply { this.terminal = terminal }

    fun withGate(gate: String?) = apply { this.gate = gate }

    fun withCheckInDesk(checkInDesk: String?) = apply { this.checkInDesk = checkInDesk }

    fun build() = FlightDetailLegDto(
        airport = airport,
        scheduledTime = scheduledTime,
        revisedTime = revisedTime,
        predictedTime = predictedTime,
        terminal = terminal,
        gate = gate,
        checkInDesk = checkInDesk,
    )
}

fun flightDetailLegDto(block: FlightDetailLegDtoBuilder.() -> Unit = {}): FlightDetailLegDto =
    FlightDetailLegDtoBuilder().apply(block).build()

class FlightDetailDtoBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var status: String = "Scheduled"
    var codeshareStatus: String? = "IsOperator"
    var isCargo: Boolean = false
    var aircraft: AircraftDetailDto? = aircraftDetailDto()
    var airline: AirlineDto? = airlineDto()
    var departure: FlightDetailLegDto? = flightDetailLegDto()
    var arrival: FlightDetailLegDto? = flightDetailLegDto {
        withAirport(
            airportDetailDto {
                withIata("AGP")
                withShortName("Costa del Sol")
                withMunicipalityName("Málaga")
            },
        )
    }
    var greatCircleDistance: DistanceDto? = distanceDto()
    var lastUpdatedUtc: String? = "2026-12-03 09:00Z"

    fun withNumber(number: String) = apply { this.number = number }

    fun withCallSign(callSign: String?) = apply { this.callSign = callSign }

    fun withStatus(status: String) = apply { this.status = status }

    fun withCodeshareStatus(codeshareStatus: String?) = apply { this.codeshareStatus = codeshareStatus }

    fun withIsCargo(isCargo: Boolean) = apply { this.isCargo = isCargo }

    fun withAircraft(aircraft: AircraftDetailDto?) = apply { this.aircraft = aircraft }

    fun withAirline(airline: AirlineDto?) = apply { this.airline = airline }

    fun withDeparture(departure: FlightDetailLegDto?) = apply { this.departure = departure }

    fun withArrival(arrival: FlightDetailLegDto?) = apply { this.arrival = arrival }

    fun withGreatCircleDistance(greatCircleDistance: DistanceDto?) = apply { this.greatCircleDistance = greatCircleDistance }

    fun withLastUpdatedUtc(lastUpdatedUtc: String?) = apply { this.lastUpdatedUtc = lastUpdatedUtc }

    fun build() = FlightDetailDto(
        number = number,
        callSign = callSign,
        status = status,
        codeshareStatus = codeshareStatus,
        isCargo = isCargo,
        aircraft = aircraft,
        airline = airline,
        departure = departure,
        arrival = arrival,
        greatCircleDistance = greatCircleDistance,
        lastUpdatedUtc = lastUpdatedUtc,
    )
}

fun flightDetailDto(block: FlightDetailDtoBuilder.() -> Unit = {}): FlightDetailDto = FlightDetailDtoBuilder().apply(block).build()
