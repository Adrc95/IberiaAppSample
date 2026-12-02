package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.repository.FlightDetailRepository
import java.time.LocalDate
import javax.inject.Inject

class GetFlightDetailUseCase @Inject constructor(private val repository: FlightDetailRepository) {
    suspend operator fun invoke(
        number: String,
        date: LocalDate,
        forceRefresh: Boolean = false,
    ): Result<FlightDetail?> = repository.getFlightDetail(number, date, forceRefresh)
}
