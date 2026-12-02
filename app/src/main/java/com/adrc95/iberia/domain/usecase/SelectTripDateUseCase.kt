package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.TripDates
import java.time.LocalDate
import javax.inject.Inject

class SelectTripDateUseCase @Inject constructor() {
    operator fun invoke(
        current: TripDates,
        date: LocalDate,
        isRoundTrip: Boolean,
    ): TripDates {
        val start = current.start
        return when {
            !isRoundTrip -> TripDates(start = date, end = null)
            start == null || current.end != null -> TripDates(start = date, end = null)
            !date.isAfter(start) -> TripDates(start = date, end = null)
            else -> TripDates(start = start, end = date)
        }
    }
}
