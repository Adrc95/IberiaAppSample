package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport

interface AirportRemoteDataSource {
    suspend fun searchAirports(term: String): Result<List<Airport>>
    suspend fun searchAirportsByLocation(
        latitude: Double,
        longitude: Double,
    ): Result<List<Airport>>
}
