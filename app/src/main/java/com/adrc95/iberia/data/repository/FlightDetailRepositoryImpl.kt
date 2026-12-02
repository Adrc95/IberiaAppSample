package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.cache.TtlCache
import com.adrc95.iberia.data.datasource.FlightDetailRemoteDataSource
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.repository.FlightDetailRepository
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FlightDetailRepositoryImpl @Inject constructor(
    private val dataSource: FlightDetailRemoteDataSource,
    clock: Clock,
) : FlightDetailRepository {
    private val cache =
        TtlCache<String, FlightDetail>(
            clock = clock,
            ttl = DataConstants.FLIGHT_DETAIL_CACHE_TTL,
        )

    override suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
        forceRefresh: Boolean,
    ): Result<FlightDetail?> {
        val key = "$number|$date"
        if (!forceRefresh) {
            cache.get(key)?.let { return Result.Success(it) }
        }
        return when (val result = dataSource.getFlightDetail(number, date)) {
            is Result.Success -> {
                result.data?.let { detail -> cache.put(key, detail) }
                result
            }
            is Result.Error -> result
        }
    }
}
