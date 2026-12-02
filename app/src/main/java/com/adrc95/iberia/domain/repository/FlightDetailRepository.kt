package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import java.time.LocalDate

interface FlightDetailRepository {
    suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
        forceRefresh: Boolean = false,
    ): Result<FlightDetail?>
}
