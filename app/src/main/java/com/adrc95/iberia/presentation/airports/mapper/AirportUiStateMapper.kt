package com.adrc95.iberia.presentation.airports.mapper

import com.adrc95.iberia.presentation.airports.AirportSearchViewModel.AirportSearchUiState
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel
import com.adrc95.iberia.presentation.core.model.AirportDisplayModel
import com.adrc95.iberia.presentation.core.model.Loadable
import kotlinx.collections.immutable.toImmutableList

internal fun toUiState(
    query: String,
    text: Loadable<List<AirportDisplayModel>>,
    nearby: Loadable<List<AirportDisplayModel>>,
    locationError: LocationErrorDisplayModel?,
): AirportSearchUiState {
    val showsNearby = query.isBlank() && nearby !is Loadable.Idle

    return if (showsNearby) {
        nearby.toUiState(
            query = query,
            isNearby = true,
            locationError = locationError,
        )
    } else {
        text.toUiState(
            query = query,
            isNearby = false,
            locationError = locationError,
        )
    }
}

private fun Loadable<List<AirportDisplayModel>>.toUiState(
    query: String,
    isNearby: Boolean,
    locationError: LocationErrorDisplayModel?,
): AirportSearchUiState = when (this) {
    Loadable.Idle ->
        AirportSearchUiState(
            query = query,
            isNearby = isNearby,
            locationError = locationError,
        )

    Loadable.Loading ->
        AirportSearchUiState(
            query = query,
            isLoading = true,
            isNearby = isNearby,
            locationError = locationError,
        )

    is Loadable.Success ->
        AirportSearchUiState(
            query = query,
            airports = data.toImmutableList(),
            isNearby = isNearby,
            hasSearched = true,
            locationError = locationError,
        )

    is Loadable.Failure ->
        AirportSearchUiState(
            query = query,
            error = error,
            isNearby = isNearby,
            hasSearched = true,
            locationError = locationError,
        )
}
