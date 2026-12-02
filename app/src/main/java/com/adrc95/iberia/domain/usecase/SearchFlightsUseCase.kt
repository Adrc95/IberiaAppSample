package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.Flight
import com.adrc95.iberia.domain.repository.FlightRepository
import java.time.LocalDate
import javax.inject.Inject

class SearchFlightsUseCase @Inject constructor(private val repository: FlightRepository) {
    suspend operator fun invoke(
        originIata: String,
        destinationIata: String,
        date: LocalDate,
    ): Result<List<Flight>> = repository.searchFlights(originIata, destinationIata, date)
}
