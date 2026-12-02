package com.adrc95.iberia.framework.network.datasource

import com.adrc95.iberia.BuildConfig
import com.adrc95.iberia.data.datasource.FlightRemoteDataSource
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.framework.network.mapper.toApiWindows
import com.adrc95.iberia.framework.network.mapper.toDomainOrNull
import com.adrc95.iberia.framework.network.service.AeroDataBoxService
import com.adrc95.iberia.framework.tryCall
import java.time.LocalDate
import javax.inject.Inject

class FlightRemoteDataSourceImpl @Inject constructor(private val service: AeroDataBoxService) : FlightRemoteDataSource {
    override suspend fun searchFlights(
        originIata: String,
        destinationIata: String,
        date: LocalDate,
    ): Result<List<Flight>> {
        if (BuildConfig.RAPIDAPI_KEY.isBlank()) {
            return Result.Error(AppError.MissingCredentials)
        }
        val flights = mutableListOf<Flight>()
        for ((from, to) in date.toApiWindows()) {
            val result =
                tryCall {
                    service
                        .getAirportDepartures(
                            airportIata = originIata,
                            fromDateTime = from,
                            toDateTime = to,
                        )?.departures
                        .orEmpty()
                        .mapNotNull { it.toDomainOrNull(originIata) }
                        .filter { it.arrival.airportIata == destinationIata }
                }
            when (result) {
                is Result.Error -> return result
                is Result.Success -> flights += result.data
            }
        }
        return Result.Success(flights.sortedBy { it.departure.time })
    }
}
