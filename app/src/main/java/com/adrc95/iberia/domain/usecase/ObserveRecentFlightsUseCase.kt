package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.RecentFlight
import com.adrc95.iberia.domain.repository.RecentFlightsRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveRecentFlightsUseCase @Inject constructor(private val repository: RecentFlightsRepository) {
    operator fun invoke(): Flow<List<RecentFlight>> = repository.observeRecentFlights()
}
