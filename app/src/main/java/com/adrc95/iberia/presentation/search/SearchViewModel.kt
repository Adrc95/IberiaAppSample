package com.adrc95.iberia.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.ObserveRecentFlightsUseCase
import com.adrc95.iberia.domain.usecase.RemoveRecentFlightUseCase
import com.adrc95.iberia.domain.usecase.SaveLastSearchUseCase
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.navigation.AirportField
import com.adrc95.iberia.presentation.search.mapper.toDisplayModel
import com.adrc95.iberia.presentation.search.mapper.toSavedAirport
import com.adrc95.iberia.presentation.search.mapper.toUiState
import com.adrc95.iberia.presentation.search.model.PassengersDisplayModel
import com.adrc95.iberia.presentation.search.model.RecentFlightDisplayModel
import com.adrc95.iberia.presentation.search.model.TripDatesDisplayModel
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val getLastSearch: GetLastSearchUseCase,
    private val saveLastSearch: SaveLastSearchUseCase,
    observeRecentFlights: ObserveRecentFlightsUseCase,
    private val removeRecentFlight: RemoveRecentFlightUseCase,
) : ViewModel() {
    private val search: StateFlow<LastSearch> =
        getLastSearch()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = LastSearch(),
            )

    private val recentFlights: StateFlow<ImmutableList<RecentFlightDisplayModel>> =
        observeRecentFlights()
            .map { flights -> flights.map { it.toDisplayModel() }.toImmutableList() }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = persistentListOf(),
            )

    val uiState: StateFlow<SearchUiState> =
        combine(search, recentFlights) { saved, recents ->
            saved.toUiState().copy(recentFlights = recents)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
            initialValue = SearchUiState(),
        )

    fun onTripTypeChange(tripType: TripTypeDisplayModel) = update { saved ->
        saved.copy(isRoundTrip = tripType == TripTypeDisplayModel.ROUND_TRIP)
    }

    fun onSwap() = update { saved ->
        saved.copy(origin = saved.destination, destination = saved.origin)
    }

    fun onAirportSelected(
        field: AirportField,
        airport: AirportDisplayModel,
    ) = update { saved ->
        when (field) {
            AirportField.ORIGIN -> saved.copy(origin = airport.toSavedAirport())
            AirportField.DESTINATION -> saved.copy(destination = airport.toSavedAirport())
        }
    }

    fun onDatesSelected(
        outbound: LocalDate?,
        inbound: LocalDate?,
        isOneWay: Boolean,
    ) = update { saved ->
        val resolvedInbound =
            when {
                isOneWay -> null
                inbound != null -> inbound
                else -> outbound
            }
        saved.copy(outboundDate = outbound, inboundDate = resolvedInbound)
    }

    fun onRemoveRecentFlight(flight: RecentFlightDisplayModel) {
        viewModelScope.launch {
            removeRecentFlight(number = flight.number, date = flight.date)
        }
    }

    private fun update(transform: (LastSearch) -> LastSearch) {
        viewModelScope.launch {
            saveLastSearch(transform(getLastSearch().first()))
        }
    }

    data class SearchUiState(
        val tripType: TripTypeDisplayModel = TripTypeDisplayModel.ROUND_TRIP,
        val origin: AirportDisplayModel? = null,
        val destination: AirportDisplayModel? = null,
        val dates: TripDatesDisplayModel? = null,
        val passengers: PassengersDisplayModel =
            PassengersDisplayModel(
                travelers = R.string.passengers_travelers,
                cabin = R.string.passengers_cabin,
            ),
        val recentFlights: ImmutableList<RecentFlightDisplayModel> = persistentListOf(),
    ) {
        val canSearch: Boolean
            get() =
                origin != null &&
                    destination != null &&
                    dates != null &&
                    (tripType == TripTypeDisplayModel.ONE_WAY || dates.inboundDay.isNotBlank())
    }
}
