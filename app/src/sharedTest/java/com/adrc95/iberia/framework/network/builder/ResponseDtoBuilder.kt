package com.adrc95.iberia.framework.network.builder

import com.adrc95.iberia.framework.network.dto.AirportDto
import com.adrc95.iberia.framework.network.dto.AirportSearchResponseDto
import com.adrc95.iberia.framework.network.dto.FlightDto
import com.adrc95.iberia.framework.network.dto.FlightsResponseDto

class AirportSearchResponseDtoBuilder {
    var count: Int = 1
    var items: List<AirportDto> = listOf(airportDto())

    fun withCount(count: Int) = apply { this.count = count }

    fun withItems(items: List<AirportDto>) = apply { this.items = items }

    fun build() = AirportSearchResponseDto(count = count, items = items)
}

fun airportSearchResponseDto(block: AirportSearchResponseDtoBuilder.() -> Unit = {}): AirportSearchResponseDto =
    AirportSearchResponseDtoBuilder().apply(block).build()

class FlightsResponseDtoBuilder {
    var departures: List<FlightDto>? = listOf(flightDto())

    fun withDepartures(departures: List<FlightDto>?) = apply { this.departures = departures }

    fun build() = FlightsResponseDto(departures = departures)
}

fun flightsResponseDto(block: FlightsResponseDtoBuilder.() -> Unit = {}): FlightsResponseDto =
    FlightsResponseDtoBuilder().apply(block).build()
