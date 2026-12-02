package com.adrc95.iberia.domain.repository

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Flight
import java.time.LocalDate

interface FlightRepository {
    suspend fun searchFlights(
        originIata: String,
        destinationIata: String,
        date: LocalDate,
    ): Result<List<Flight>>
}
