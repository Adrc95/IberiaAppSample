package com.adrc95.iberia.presentation.flights

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.FlightDetail
import com.adrc95.iberia.domain.usecase.GetFlightDetailUseCase
import com.adrc95.iberia.domain.usecase.SaveRecentFlightUseCase
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import com.adrc95.iberia.presentation.core.model.Loadable
import com.adrc95.iberia.presentation.flights.mapper.toRecentFlight
import com.adrc95.iberia.presentation.navigation.Route
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel(assistedFactory = FlightDetailViewModel.Factory::class)
class FlightDetailViewModel @AssistedInject constructor(
    @Assisted private val navKey: Route.FlightDetail,
    private val getFlightDetail: GetFlightDetailUseCase,
    private val saveRecentFlight: SaveRecentFlightUseCase,
) : ViewModel() {
    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.FlightDetail): FlightDetailViewModel
    }

    private val attempts = MutableStateFlow(0)

    val uiState: StateFlow<FlightDetailUiState> =
        attempts
            .flatMapLatest { attempt -> detailFlow(attempt) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = FlightDetailUiState(
                    number = navKey.number,
                    result = Loadable.Loading,
                ),
            )

    fun onRefresh() {
        attempts.update { it + 1 }
    }

    private fun detailFlow(attempt: Int) = flow {
        emit(
            FlightDetailUiState(
                number = navKey.number,
                result = Loadable.Loading,
            ),
        )

        val date = LocalDate.parse(navKey.date)

        emit(
            when (
                val result = getFlightDetail(
                    navKey.number,
                    date,
                    forceRefresh = attempt > 0,
                )
            ) {
                is Result.Success -> {
                    result.data?.let { flight ->
                        saveRecentFlight(
                            flight.toRecentFlight(
                                date = date,
                                queriedAt = System.currentTimeMillis(),
                            ),
                        )
                    }

                    FlightDetailUiState(
                        number = navKey.number,
                        result = Loadable.Success(result.data),
                        updatedAtMillis = System.currentTimeMillis(),
                    )
                }

                is Result.Error ->
                    FlightDetailUiState(
                        number = navKey.number,
                        result = Loadable.Failure(result.error),
                    )
            },
        )
    }

    data class FlightDetailUiState(
        val number: String = "",
        val result: Loadable<FlightDetail?> = Loadable.Idle,
        val updatedAtMillis: Long? = null,
    )
}
