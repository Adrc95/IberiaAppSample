package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.DEFAULT_TRIP_DAYS
import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.model.TripDates
import javax.inject.Inject

class ResolveTripDatesUseCase @Inject constructor() {
    operator fun invoke(
        search: LastSearch,
        picked: TripDates?,
    ): TripDates {
        if (picked != null) return picked
        val start = search.outboundDate
        val end =
            search.inboundDate
                ?: start
                    ?.takeIf { search.isRoundTrip }
                    ?.plusDays(DEFAULT_TRIP_DAYS.toLong())
        return TripDates(start = start, end = end)
    }
}
