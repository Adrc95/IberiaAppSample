package com.adrc95.iberia.presentation.flights

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.usecase.GetFlightSearchCriteriaUseCase
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.SearchFlightsUseCase
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import com.adrc95.iberia.presentation.core.mapper.toDisplayModel
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.flights.mapper.toDisplayModel
import com.adrc95.iberia.presentation.flights.model.FlightDisplayModel
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class FlightsViewModel @Inject constructor(
    getLastSearch: GetLastSearchUseCase,
    private val searchFlights: SearchFlightsUseCase,
    private val getFlightSearchCriteria: GetFlightSearchCriteriaUseCase,
) : ViewModel() {
    private val refreshes = MutableStateFlow(0)
    private val selectedLeg = MutableStateFlow(FlightLegType.Outbound)

    val uiState: StateFlow<FlightsUiState> =
        combine(getLastSearch(), refreshes, selectedLeg) { saved, _, leg ->
            saved to leg
        }.flatMapLatest { (saved, leg) -> searchFlow(saved, leg) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = FlightsUiState(),
            )

    fun onRefresh() {
        refreshes.update { it + 1 }
    }

    fun onLegSelected(leg: FlightLegType) {
        selectedLeg.value = leg
    }

    private fun searchFlow(
        saved: LastSearch,
        leg: FlightLegType,
    ): Flow<FlightsUiState> = flow {
        val criteria = getFlightSearchCriteria(saved, leg)

        val header =
            FlightsUiState(
                leg = leg,
                hasReturn = saved.isRoundTrip && saved.inboundDate != null,
                origin = criteria.origin?.toDisplayModel(),
                destination = criteria.destination?.toDisplayModel(),
                date = criteria.date,
                returnDate = saved.inboundDate,
            )

        if (criteria.isIncomplete) {
            emit(header.copy(isMissingRoute = true))
            return@flow
        }

        emit(header.copy(isLoading = true))

        emit(
            when (
                val result = searchFlights(
                    criteria.origin!!.iata,
                    criteria.destination!!.iata,
                    criteria.date!!,
                )
            ) {
                is Result.Success ->
                    header.copy(
                        flights = result.data
                            .map { it.toDisplayModel() }
                            .toImmutableList(),
                        hasSearched = true,
                    )

                is Result.Error -> header.copy(error = result.error, hasSearched = true)
            },
        )
    }

    data class FlightsUiState(
        val leg: FlightLegType = FlightLegType.Outbound,
        val hasReturn: Boolean = false,
        val origin: AirportDisplayModel? = null,
        val destination: AirportDisplayModel? = null,
        val date: LocalDate? = null,
        val returnDate: LocalDate? = null,
        val flights: ImmutableList<FlightDisplayModel> = persistentListOf(),
        val isLoading: Boolean = false,
        val error: AppError? = null,
        val hasSearched: Boolean = false,
        val isMissingRoute: Boolean = false,
    ) {
        val isEmpty: Boolean
            get() = hasSearched && !isLoading && error == null && flights.isEmpty()

        val isInitial: Boolean
            get() = !hasSearched && !isLoading && error == null && !isMissingRoute
    }
}
