package com.adrc95.iberia.domain.builder

import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.model.FlightDetailLeg
import com.adrc95.iberia.domain.model.FlightStatus

class FlightDetailLegBuilder {
    var iata: String = "MAD"
    var airportName: String = "Barajas"
    var city: String = "Madrid"
    var scheduled: String = "20:40"
    var revised: String? = null
    var predicted: String? = null
    var terminal: String? = "4"
    var gate: String? = "J50"
    var checkInDesk: String? = "Mostrador 210"
    var latitude: Double? = 40.4722
    var longitude: Double? = -3.5608

    fun withIata(iata: String) = apply { this.iata = iata }

    fun withAirportName(airportName: String) = apply { this.airportName = airportName }

    fun withCity(city: String) = apply { this.city = city }

    fun withScheduled(scheduled: String) = apply { this.scheduled = scheduled }

    fun withRevised(revised: String?) = apply { this.revised = revised }

    fun withPredicted(predicted: String?) = apply { this.predicted = predicted }

    fun withTerminal(terminal: String?) = apply { this.terminal = terminal }

    fun withGate(gate: String?) = apply { this.gate = gate }

    fun withCheckInDesk(checkInDesk: String?) = apply { this.checkInDesk = checkInDesk }

    fun withLatitude(latitude: Double?) = apply { this.latitude = latitude }

    fun withLongitude(longitude: Double?) = apply { this.longitude = longitude }

    fun build() = FlightDetailLeg(
        iata = iata,
        airportName = airportName,
        city = city,
        scheduled = scheduled,
        revised = revised,
        predicted = predicted,
        terminal = terminal,
        gate = gate,
        checkInDesk = checkInDesk,
        latitude = latitude,
        longitude = longitude,
    )
}

fun flightDetailLeg(block: FlightDetailLegBuilder.() -> Unit = {}): FlightDetailLeg = FlightDetailLegBuilder().apply(block).build()

class FlightDetailBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var airline: String = "Iberia"
    var aircraftModel: String? = "Airbus A320"
    var registration: String? = "EC-MXY"
    var modeS: String? = "345678"
    var photoUrl: String? = "https://example.com/plane.jpg"
    var photoAuthor: String? = "Autor"
    var status: FlightStatus = FlightStatus.Scheduled
    var isCargo: Boolean = false
    var codeshareStatus: String? = "IsOperator"
    var departure: FlightDetailLeg = flightDetailLeg()
    var arrival: FlightDetailLeg = flightDetailLeg {
        withIata("AGP")
        withAirportName("Costa del Sol")
        withCity("Málaga")
        withScheduled("21:55")
    }
    var distanceKm: Int? = 431
    var distanceNm: Int? = 233

    fun withNumber(number: String) = apply { this.number = number }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraftModel(aircraftModel: String?) = apply { this.aircraftModel = aircraftModel }

    fun withRegistration(registration: String?) = apply { this.registration = registration }

    fun withModeS(modeS: String?) = apply { this.modeS = modeS }

    fun withPhotoUrl(photoUrl: String?) = apply { this.photoUrl = photoUrl }

    fun withPhotoAuthor(photoAuthor: String?) = apply { this.photoAuthor = photoAuthor }

    fun withStatus(status: FlightStatus) = apply { this.status = status }

    fun withIsCargo(isCargo: Boolean) = apply { this.isCargo = isCargo }

    fun withCodeshareStatus(codeshareStatus: String?) = apply { this.codeshareStatus = codeshareStatus }

    fun withDeparture(departure: FlightDetailLeg) = apply { this.departure = departure }

    fun withArrival(arrival: FlightDetailLeg) = apply { this.arrival = arrival }

    fun withDistanceKm(distanceKm: Int?) = apply { this.distanceKm = distanceKm }

    fun withDistanceNm(distanceNm: Int?) = apply { this.distanceNm = distanceNm }

    fun build() = FlightDetail(
        number = number,
        callSign = callSign,
        airline = airline,
        aircraftModel = aircraftModel,
        registration = registration,
        modeS = modeS,
        photoUrl = photoUrl,
        photoAuthor = photoAuthor,
        status = status,
        isCargo = isCargo,
        codeshareStatus = codeshareStatus,
        departure = departure,
        arrival = arrival,
        distanceKm = distanceKm,
        distanceNm = distanceNm,
    )
}

fun flightDetail(block: FlightDetailBuilder.() -> Unit = {}): FlightDetail = FlightDetailBuilder().apply(block).build()
