package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.builder.flightDetail
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import java.time.LocalDate

class FakeFlightDetailRemoteDataSource(
    private val flight: FlightDetail? = flightDetail(),
    private val error: AppError? = null,
) : FlightDetailRemoteDataSource {
    var calls: Int = 0
        private set

    override suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
    ): Result<FlightDetail?> {
        calls++
        return error?.let { Result.Error(it) } ?: Result.Success(flight)
    }
}
