package com.adrc95.iberia.presentation.search.mapper

import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.model.SavedAirport
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.core.util.shortDate
import com.adrc95.iberia.presentation.core.util.weekdayShort
import com.adrc95.iberia.presentation.search.SearchViewModel.SearchUiState
import com.adrc95.iberia.presentation.search.model.TripDatesDisplayModel
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel
import java.time.LocalDate

internal fun LastSearch.toUiState(): SearchUiState {
    val outbound = outboundDate
    val inbound = inboundDate

    return SearchUiState(
        tripType =
        if (isRoundTrip) {
            TripTypeDisplayModel.ROUND_TRIP
        } else {
            TripTypeDisplayModel.ONE_WAY
        },
        origin = origin?.toDisplayModel(),
        destination = destination?.toDisplayModel(),
        dates =
        outbound?.toTripDates(
            isRoundTrip = isRoundTrip,
            inbound = inbound,
        ),
    )
}

internal fun AirportDisplayModel.toSavedAirport(): SavedAirport = SavedAirport(
    iata = iata,
    name = name,
    city = city,
    country = country,
)

private fun SavedAirport.toDisplayModel(): AirportDisplayModel = AirportDisplayModel(
    iata = iata,
    name = name,
    city = city,
    country = country,
)

private fun LocalDate.toTripDates(
    isRoundTrip: Boolean,
    inbound: LocalDate?,
): TripDatesDisplayModel = TripDatesDisplayModel(
    outboundDay = shortDate(),
    outboundWeekday = weekdayShort(),
    inboundDay = if (isRoundTrip) inbound?.shortDate().orEmpty() else "",
    inboundWeekday = if (isRoundTrip) inbound?.weekdayShort().orEmpty() else "",
)
