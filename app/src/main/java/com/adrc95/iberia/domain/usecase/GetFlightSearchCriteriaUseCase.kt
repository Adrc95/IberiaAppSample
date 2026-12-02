package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.domain.model.FlightSearchCriteria
import com.adrc95.iberia.domain.model.LastSearch
import javax.inject.Inject

class GetFlightSearchCriteriaUseCase @Inject constructor() {
    operator fun invoke(
        search: LastSearch,
        leg: FlightLegType,
    ): FlightSearchCriteria = when (leg) {
        FlightLegType.Outbound ->
            FlightSearchCriteria(
                origin = search.origin,
                destination = search.destination,
                date = search.outboundDate,
            )

        FlightLegType.Return ->
            FlightSearchCriteria(
                origin = search.destination,
                destination = search.origin,
                date = search.inboundDate,
            )
    }
}
