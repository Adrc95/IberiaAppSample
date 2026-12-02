package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.datasource.LocationDataSource
import com.adrc95.iberia.domain.model.Location
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.domain.repository.LocationRepository
import java.time.Clock
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Singleton
class LocationRepositoryImpl @Inject constructor(
    private val dataSource: LocationDataSource,
    private val clock: Clock,
) : LocationRepository {
    private val mutex = Mutex()
    private var cached: Location? = null
    private var cachedAt: Long = 0L

    override suspend fun getCurrentLocation(): LocationResult {
        mutex.withLock {
            val location = cached
            if (location != null && isFresh(cachedAt)) {
                return LocationResult.Available(location)
            }
        }
        val result = dataSource.currentLocation()
        if (result is LocationResult.Available) {
            mutex.withLock {
                cached = result.location
                cachedAt = clock.millis()
            }
        }
        return result
    }

    private fun isFresh(timestamp: Long): Boolean = clock.millis() - timestamp <= DataConstants.LOCATION_CACHE_TTL.toMillis()
}
