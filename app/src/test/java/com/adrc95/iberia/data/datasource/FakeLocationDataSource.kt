package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.model.Location
import com.adrc95.iberia.domain.model.LocationResult

class FakeLocationDataSource(var result: LocationResult = LocationResult.Available(Location(42.4606, -2.3201))) : LocationDataSource {
    var calls: Int = 0
        private set

    override suspend fun currentLocation(): LocationResult {
        calls++
        return result
    }
}
