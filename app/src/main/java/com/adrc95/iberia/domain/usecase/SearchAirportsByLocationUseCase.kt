package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.domain.repository.AirportRepository
import javax.inject.Inject

class SearchAirportsByLocationUseCase @Inject constructor(private val repository: AirportRepository) {
    suspend operator fun invoke(
        latitude: Double,
        longitude: Double,
    ): Result<List<Airport>> = repository.searchByLocation(
        latitude = latitude,
        longitude = longitude,
    )
}
