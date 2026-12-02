package com.adrc95.iberia.presentation.search.composable

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.search.SearchViewModel
import com.adrc95.iberia.presentation.search.model.TripTypeDisplayModel

@Composable
fun RouteSearchPanel(
    modifier: Modifier = Modifier,
    state: SearchViewModel.SearchUiState,
    onTripTypeChange: (TripTypeDisplayModel) -> Unit,
    onSwap: () -> Unit,
    onSearch: () -> Unit,
    onDatesClick: () -> Unit,
    onOriginClick: () -> Unit,
    onDestinationClick: () -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceContainerHigh),
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            PanelHeader(tripType = state.tripType, onTripTypeChange = onTripTypeChange)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AirportFieldCard(airport = state.origin, isDestination = false, onClick = onOriginClick)
                SwapButton(onSwap = onSwap)
                AirportFieldCard(airport = state.destination, isDestination = true, onClick = onDestinationClick)
            }
            DatesAndPassengersRow(state = state, onDatesClick = onDatesClick)
            SearchButton(onSearch = onSearch, enabled = state.canSearch)
        }
    }
}
