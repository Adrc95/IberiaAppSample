package com.adrc95.iberia.framework.network.datasource

import com.adrc95.iberia.BuildConfig
import com.adrc95.iberia.data.datasource.FlightDetailRemoteDataSource
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.framework.network.mapper.toDomain
import com.adrc95.iberia.framework.network.service.AeroDataBoxService
import com.adrc95.iberia.framework.tryCall
import java.time.LocalDate
import javax.inject.Inject

class FlightDetailRemoteDataSourceImpl @Inject constructor(private val service: AeroDataBoxService) : FlightDetailRemoteDataSource {

    override suspend fun getFlightDetail(
        number: String,
        date: LocalDate,
    ): Result<FlightDetail?> {
        if (BuildConfig.RAPIDAPI_KEY.isBlank()) {
            return Result.Error(AppError.MissingCredentials)
        }
        return tryCall {
            service.getFlightDetail(
                number = number.replace(" ", ""),
                date = date.toString(),
            )
                ?.firstOrNull()
                ?.toDomain()
        }
    }
}
