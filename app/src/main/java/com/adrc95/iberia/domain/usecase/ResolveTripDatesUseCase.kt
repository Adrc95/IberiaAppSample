package com.adrc95.iberia.domain.usecase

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
        val end = if (search.isRoundTrip) search.inboundDate else null
        return TripDates(start = start, end = end)
    }
}
