package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.cache.TtlCache
import com.adrc95.iberia.data.datasource.FlightRemoteDataSource
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.domain.repository.FlightRepository
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FlightRepositoryImpl @Inject constructor(
    private val remoteDataSource: FlightRemoteDataSource,
    clock: Clock,
) : FlightRepository {
    private val cache =
        TtlCache<String, List<Flight>>(
            clock = clock,
            ttl = DataConstants.FLIGHT_CACHE_TTL,
        )

    override suspend fun searchFlights(
        originIata: String,
        destinationIata: String,
        date: LocalDate,
    ): Result<List<Flight>> {
        val key = "$originIata|$destinationIata|$date"
        cache.get(key)?.let { return Result.Success(it) }
        return when (val result = remoteDataSource.searchFlights(originIata, destinationIata, date)) {
            is Result.Success -> {
                cache.put(key, result.data)
                result
            }
            is Result.Error -> result
        }
    }
}
