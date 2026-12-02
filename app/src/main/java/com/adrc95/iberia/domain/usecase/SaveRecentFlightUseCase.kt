package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import javax.inject.Inject

class SaveRecentFlightUseCase @Inject constructor(private val repository: RecentFlightsRepository) {
    suspend operator fun invoke(flight: RecentFlight) = repository.saveRecentFlight(flight)
}
