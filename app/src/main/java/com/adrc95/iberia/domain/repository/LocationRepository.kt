package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.model.LocationResult

interface LocationRepository {
    suspend fun getCurrentLocation(): LocationResult
}
