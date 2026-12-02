package com.adrc95.iberia.presentation.airports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.domain.usecase.GetCurrentLocationUseCase
import com.adrc95.iberia.domain.usecase.SearchAirportsByLocationUseCase
import com.adrc95.iberia.domain.usecase.SearchAirportsUseCase
import com.adrc95.iberia.presentation.airports.mapper.toErrorDisplayModel
import com.adrc95.iberia.presentation.airports.mapper.toUiState
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel
import com.adrc95.iberia.presentation.core.PresentationConstants.MIN_SEARCH_LENGTH
import com.adrc95.iberia.presentation.core.PresentationConstants.SEARCH_DEBOUNCE_MILLIS
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import com.adrc95.iberia.presentation.core.mapper.toDisplayModel
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.core.model.Loadable
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class AirportSearchViewModel @Inject constructor(
    private val searchAirports: SearchAirportsUseCase,
    private val searchAirportsByLocation: SearchAirportsByLocationUseCase,
    private val getCurrentLocation: GetCurrentLocationUseCase,
) : ViewModel() {
    private val query = MutableStateFlow("")
    private val retries = MutableStateFlow(0)
    private val locationError = MutableStateFlow<LocationErrorDisplayModel?>(null)
    private val locationRequests = MutableStateFlow(0)

    private val nearby: StateFlow<Loadable<List<AirportDisplayModel>>> =
        locationRequests
            .flatMapLatest { request -> nearbyFlow(showErrors = request > 0) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = Loadable.Loading,
            )
    private val textResult: Flow<Loadable<List<AirportDisplayModel>>> =
        combine(
            query
                .debounce(SEARCH_DEBOUNCE_MILLIS.milliseconds)
                .map { it.trim() }
                .distinctUntilChanged(),
            retries,
        ) { term, _ -> term }
            .flatMapLatest { term -> searchFlow(term) }

    val uiState: StateFlow<AirportSearchUiState> =
        combine(
            query,
            textResult,
            nearby,
            locationError,
        ) { term, result, nearbyState, error ->
            toUiState(
                query = term,
                text = result,
                nearby = nearbyState,
                locationError = error,
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
            initialValue = AirportSearchUiState(),
        )

    fun onQueryChange(value: String) {
        query.value = value
    }

    fun onRetry() {
        val showsNearby = query.value.isBlank() && nearby.value !is Loadable.Idle

        if (showsNearby) {
            onUseCurrentLocation()
        } else {
            retries.update { it + 1 }
        }
    }

    fun onUseCurrentLocation() {
        locationRequests.update { it + 1 }
    }

    private fun nearbyFlow(showErrors: Boolean): Flow<Loadable<List<AirportDisplayModel>>> = flow {
        emit(Loadable.Loading)

        when (val position = getCurrentLocation()) {
            is LocationResult.Available ->
                emit(
                    searchNearby(
                        latitude = position.location.latitude,
                        longitude = position.location.longitude,
                    ),
                )

            else -> {
                if (showErrors) {
                    locationError.value = position.toErrorDisplayModel()
                }
                emit(Loadable.Idle)
            }
        }
    }

    fun onLocationPermissionDenied() {
        locationError.value = LocationErrorDisplayModel.PermissionDenied
    }

    fun onLocationErrorShown() {
        locationError.value = null
    }

    private suspend fun searchNearby(
        latitude: Double,
        longitude: Double,
    ): Loadable<List<AirportDisplayModel>> = when (val result = searchAirportsByLocation(latitude, longitude)) {
        is Result.Success -> Loadable.Success(result.data.map { it.toDisplayModel() })
        is Result.Error -> Loadable.Failure(result.error)
    }

    private fun searchFlow(term: String): Flow<Loadable<List<AirportDisplayModel>>> = flow {
        if (term.length < MIN_SEARCH_LENGTH) {
            emit(Loadable.Idle)
            return@flow
        }
        emit(Loadable.Loading)
        emit(
            when (val result = searchAirports(term)) {
                is Result.Success -> Loadable.Success(result.data.map { it.toDisplayModel() })
                is Result.Error -> Loadable.Failure(result.error)
            },
        )
    }

    data class AirportSearchUiState(
        val query: String = "",
        val airports: ImmutableList<AirportDisplayModel> = persistentListOf(),
        val isLoading: Boolean = false,
        val error: AppError? = null,
        val isNearby: Boolean = false,
        val hasSearched: Boolean = false,
        val locationError: LocationErrorDisplayModel? = null,
    ) {
        val isIdle: Boolean
            get() = !isLoading && error == null && !hasSearched && !isNearby && airports.isEmpty()
    }
}
