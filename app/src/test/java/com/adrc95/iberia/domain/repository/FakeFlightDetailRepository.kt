package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.repository.FlightDetailRepository
import java.time.LocalDate

class FakeFlightDetailRepository(var result: Result<FlightDetail?> = Result.Success(null)) : FlightDetailRepository {
    var calls: Int = 0
        private set

    override suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
        forceRefresh: Boolean,
    ): Result<FlightDetail?> {
        calls++
        return result
    }
}
