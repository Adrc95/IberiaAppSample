package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.domain.repository.LocationRepository
import javax.inject.Inject

class GetCurrentLocationUseCase @Inject constructor(private val repository: LocationRepository) {
    suspend operator fun invoke(): LocationResult = repository.getCurrentLocation()
}
