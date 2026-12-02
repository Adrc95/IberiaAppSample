package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import java.time.LocalDate
import javax.inject.Inject

class RemoveRecentFlightUseCase @Inject constructor(private val repository: RecentFlightsRepository) {
    suspend operator fun invoke(
        number: String,
        date: LocalDate,
    ) = repository.removeRecentFlight(number, date)
}
