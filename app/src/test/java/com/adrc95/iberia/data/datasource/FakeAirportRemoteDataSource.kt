package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.builder.airport
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport

class FakeAirportRemoteDataSource(
    private val airports: List<Airport> = listOf(airport()),
    private val error: AppError? = null,
) : AirportRemoteDataSource {
    var calls: Int = 0
        private set

    var locationCalls: Int = 0
        private set

    override suspend fun searchAirports(term: String): Result<List<Airport>> {
        calls++
        return error?.let { Result.Error(it) } ?: Result.Success(airports)
    }

    override suspend fun searchAirportsByLocation(
        latitude: Double,
        longitude: Double,
    ): Result<List<Airport>> {
        locationCalls++
        return error?.let { Result.Error(it) } ?: Result.Success(airports)
    }
}
