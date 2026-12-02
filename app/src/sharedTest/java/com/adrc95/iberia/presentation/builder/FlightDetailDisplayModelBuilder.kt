package com.adrc95.iberia.presentation.builder

import com.adrc95.iberia.presentation.flights.model.FlightDetailDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightDetailLegDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightStatusDisplayModel

class FlightDetailLegDisplayModelBuilder {
    var iata: String = "MAD"
    var airport: String = "Barajas"
    var city: String = "Madrid"
    var time: String = "11:00"
    var revisedTime: String? = null
    var terminal: String = "4"
    var gate: String = "J50"
    var latitude: Double? = 40.4722
    var longitude: Double? = -3.5608

    fun withIata(iata: String) = apply { this.iata = iata }

    fun withAirport(airport: String) = apply { this.airport = airport }

    fun withCity(city: String) = apply { this.city = city }

    fun withTime(time: String) = apply { this.time = time }

    fun withRevisedTime(revisedTime: String?) = apply { this.revisedTime = revisedTime }

    fun withTerminal(terminal: String) = apply { this.terminal = terminal }

    fun withGate(gate: String) = apply { this.gate = gate }

    fun withLatitude(latitude: Double?) = apply { this.latitude = latitude }

    fun withLongitude(longitude: Double?) = apply { this.longitude = longitude }

    fun build() = FlightDetailLegDisplayModel(
        iata = iata,
        airport = airport,
        city = city,
        time = time,
        revisedTime = revisedTime,
        terminal = terminal,
        gate = gate,
        latitude = latitude,
        longitude = longitude,
    )
}

fun flightDetailLegDisplay(block: FlightDetailLegDisplayModelBuilder.() -> Unit = {}): FlightDetailLegDisplayModel =
    FlightDetailLegDisplayModelBuilder().apply(block).build()

class FlightDetailDisplayModelBuilder {
    var number: String = "IB 3137"
    var callSign: String? = "IBE3137"
    var airline: String = "Iberia"
    var aircraftLine: String = "Airbus A320"
    var status: FlightStatusDisplayModel = FlightStatusDisplayModel.Scheduled
    var photoUrl: String? = null
    var photoAuthor: String? = null
    var departure: FlightDetailLegDisplayModel = flightDetailLegDisplay()
    var arrival: FlightDetailLegDisplayModel = flightDetailLegDisplay {
        withIata("AGP")
        withAirport("Costa del Sol")
        withCity("Málaga")
        withTime("12:15")
        withTerminal("1")
        withGate("")
        withLatitude(36.6749)
        withLongitude(-4.4991)
    }
    var checkInDesk: String = "Mostrador 210"
    var distanceKm: Int? = 431
    var distanceNm: Int? = 233
    var aircraftModel: String = "Airbus A320"
    var registration: String = "EC-MXY"
    var modeS: String = "345678"
    var operator: String = "Iberia"
    var codeshareStatus: String? = "IsOperator"
    var isCargo: Boolean = false

    fun withNumber(number: String) = apply { this.number = number }

    fun withCallSign(callSign: String?) = apply { this.callSign = callSign }

    fun withAirline(airline: String) = apply { this.airline = airline }

    fun withAircraftLine(aircraftLine: String) = apply { this.aircraftLine = aircraftLine }

    fun withStatus(status: FlightStatusDisplayModel) = apply { this.status = status }

    fun withPhotoUrl(photoUrl: String?) = apply { this.photoUrl = photoUrl }

    fun withPhotoAuthor(photoAuthor: String?) = apply { this.photoAuthor = photoAuthor }

    fun withDeparture(departure: FlightDetailLegDisplayModel) = apply { this.departure = departure }

    fun withArrival(arrival: FlightDetailLegDisplayModel) = apply { this.arrival = arrival }

    fun withCheckInDesk(checkInDesk: String) = apply { this.checkInDesk = checkInDesk }

    fun withDistanceKm(distanceKm: Int?) = apply { this.distanceKm = distanceKm }

    fun withDistanceNm(distanceNm: Int?) = apply { this.distanceNm = distanceNm }

    fun withAircraftModel(aircraftModel: String) = apply { this.aircraftModel = aircraftModel }

    fun withRegistration(registration: String) = apply { this.registration = registration }

    fun withModeS(modeS: String) = apply { this.modeS = modeS }

    fun withOperator(operator: String) = apply { this.operator = operator }

    fun withCodeshareStatus(codeshareStatus: String?) = apply { this.codeshareStatus = codeshareStatus }

    fun withIsCargo(isCargo: Boolean) = apply { this.isCargo = isCargo }

    fun build() = FlightDetailDisplayModel(
        number = number,
        callSign = callSign,
        airline = airline,
        aircraftLine = aircraftLine,
        status = status,
        photoUrl = photoUrl,
        photoAuthor = photoAuthor,
        departure = departure,
        arrival = arrival,
        checkInDesk = checkInDesk,
        distanceKm = distanceKm,
        distanceNm = distanceNm,
        aircraftModel = aircraftModel,
        registration = registration,
        modeS = modeS,
        operator = operator,
        codeshareStatus = codeshareStatus,
        isCargo = isCargo,
    )
}

fun flightDetailDisplay(block: FlightDetailDisplayModelBuilder.() -> Unit = {}): FlightDetailDisplayModel =
    FlightDetailDisplayModelBuilder().apply(block).build()
