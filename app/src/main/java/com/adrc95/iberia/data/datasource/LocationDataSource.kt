package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.model.LocationResult

interface LocationDataSource {
    suspend fun currentLocation(): LocationResult
}
