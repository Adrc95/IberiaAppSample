package com.adrc95.iberia.presentation.airports.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.airports.composable.AirportEmptyState
import com.adrc95.iberia.presentation.airports.composable.AirportErrorState
import com.adrc95.iberia.presentation.airports.composable.AirportIdleHint
import com.adrc95.iberia.presentation.airports.composable.AirportList
import com.adrc95.iberia.presentation.airports.composable.AirportListSkeleton
import com.adrc95.iberia.presentation.airports.composable.AirportSearchField
import com.adrc95.iberia.presentation.airports.composable.GeoLocationCard
import com.adrc95.iberia.presentation.airports.composable.LocationErrorDialog

@Composable
internal fun IdleContent(
    modifier: Modifier = Modifier,
    onUseCurrentLocation: () -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        GeoLocationCard(
            nearest =
            stringResource(
                id = R.string.airports_nearest,
            ),
            onClick = onUseCurrentLocation,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Box(
            modifier =
            Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            AirportIdleHint()
        }
    }
}
