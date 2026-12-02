package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import java.time.LocalDate

interface FlightDetailRemoteDataSource {
    suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
    ): Result<FlightDetail?>
}
