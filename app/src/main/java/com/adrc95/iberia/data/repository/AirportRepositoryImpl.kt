package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.cache.TtlCache
import com.adrc95.iberia.data.datasource.AirportRemoteDataSource
import com.adrc95.iberia.data.model.CoordinatesKey
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Airport
import com.adrc95.iberia.domain.repository.AirportRepository
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AirportRepositoryImpl @Inject constructor(
    private val remoteDataSource: AirportRemoteDataSource,
    clock: Clock,
) : AirportRepository {
    private val termCache =
        TtlCache<String, List<Airport>>(
            clock = clock,
            ttl = DataConstants.AIRPORT_CACHE_TTL,
        )

    private val locationCache =
        TtlCache<CoordinatesKey, List<Airport>>(
            clock = clock,
            ttl = DataConstants.AIRPORT_CACHE_TTL,
        )

    override suspend fun search(term: String): Result<List<Airport>> {
        val normalized = term.trim().lowercase()
        if (normalized.isEmpty()) return Result.Success(emptyList())
        termCache.get(normalized)?.let { return Result.Success(it) }
        return when (val result = remoteDataSource.searchAirports(normalized)) {
            is Result.Success -> {
                termCache.put(normalized, result.data)
                result
            }
            is Result.Error -> result
        }
    }

    override suspend fun searchByLocation(
        latitude: Double,
        longitude: Double,
    ): Result<List<Airport>> {
        val key = CoordinatesKey(latitude, longitude)
        locationCache.get(key)?.let { return Result.Success(it) }
        return when (val result = remoteDataSource.searchAirportsByLocation(latitude, longitude)) {
            is Result.Success -> {
                locationCache.put(key, result.data)
                result
            }
            is Result.Error -> result
        }
    }
}
