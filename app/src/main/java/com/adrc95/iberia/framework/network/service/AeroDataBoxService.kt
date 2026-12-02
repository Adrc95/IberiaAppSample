package com.adrc95.iberia.framework.network.service

import com.adrc95.iberia.framework.network.NetworkConstants.FLIGHT_DIRECTION_DEPARTURE
import com.adrc95.iberia.framework.network.dto.AirportSearchResponseDto
import com.adrc95.iberia.framework.network.dto.FlightDetailDto
import com.adrc95.iberia.framework.network.dto.FlightsResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AeroDataBoxService {
    @GET("airports/search/term")
    suspend fun searchAirports(
        @Query("q") term: String,
        @Query("limit") limit: Int = 20,
    ): AirportSearchResponseDto

    @GET("airports/search/location")
    suspend fun searchAirportsByLocation(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("radiusKm") radiusKm: Int = 100,
        @Query("limit") limit: Int = 20,
    ): AirportSearchResponseDto

    @GET("flights/airports/iata/{code}/{from}/{to}")
    suspend fun getAirportDepartures(
        @Path("code") airportIata: String,
        @Path("from") fromDateTime: String,
        @Path("to") toDateTime: String,
        @Query("direction") direction: String = FLIGHT_DIRECTION_DEPARTURE,
        @Query("withLeg") withLeg: Boolean = true,
        @Query("withCodeshared") withCodeshared: Boolean = false,
        @Query("withCargo") withCargo: Boolean = false,
        @Query("withPrivate") withPrivate: Boolean = false,
    ): Response<FlightsResponseDto>

    @GET("flights/number/{number}/{date}")
    suspend fun getFlightDetail(
        @Path("number") number: String,
        @Path("date") date: String,
        @Query("withAircraftImage") withAircraftImage: Boolean = true,
        @Query("withLocation") withLocation: Boolean = false,
    ): Response<List<FlightDetailDto>>
}
