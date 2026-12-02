package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.builder.flight
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Flight
import java.time.LocalDate

class FakeFlightRemoteDataSource(
    private val flights: List<Flight> = listOf(flight()),
    private val error: AppError? = null,
) : FlightRemoteDataSource {
    var calls: Int = 0
        private set

    override suspend fun searchFlights(
        originIata: String,
        destinationIata: String,
        date: LocalDate,
    ): Result<List<Flight>> {
        calls++
        return error?.let { Result.Error(it) } ?: Result.Success(flights)
    }
}
