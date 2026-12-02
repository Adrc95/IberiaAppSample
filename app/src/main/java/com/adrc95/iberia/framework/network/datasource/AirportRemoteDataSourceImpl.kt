package com.adrc95.iberia.framework.network.datasource

import com.adrc95.iberia.BuildConfig
import com.adrc95.iberia.data.datasource.AirportRemoteDataSource
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.framework.network.mapper.toDomain
import com.adrc95.iberia.framework.network.service.AeroDataBoxService
import com.adrc95.iberia.framework.tryCall
import javax.inject.Inject

class AirportRemoteDataSourceImpl @Inject constructor(private val service: AeroDataBoxService) : AirportRemoteDataSource {
    override suspend fun searchAirports(term: String): Result<List<Airport>> {
        if (BuildConfig.RAPIDAPI_KEY.isBlank()) return missingCredentials()
        return tryCall {
            service
                .searchAirports(term = term)
                .items
                .map { it.toDomain() }
                .filter { it.iata.isNotBlank() }
        }
    }

    override suspend fun searchAirportsByLocation(
        latitude: Double,
        longitude: Double,
    ): Result<List<Airport>> {
        if (BuildConfig.RAPIDAPI_KEY.isBlank()) return missingCredentials()
        return tryCall {
            service
                .searchAirportsByLocation(latitude = latitude, longitude = longitude)
                .items
                .map { it.toDomain() }
                .filter { it.iata.isNotBlank() }
        }
    }

    private fun missingCredentials(): Result.Error = Result.Error(AppError.MissingCredentials)
}
