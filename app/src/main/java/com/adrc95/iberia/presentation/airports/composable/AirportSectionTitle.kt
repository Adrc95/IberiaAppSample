package com.adrc95.iberia.presentation.airports.composable

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.presentation.airports.composable.AirportEmptyState
import com.adrc95.iberia.presentation.airports.composable.AirportErrorState
import com.adrc95.iberia.presentation.airports.composable.AirportIdleHint
import com.adrc95.iberia.presentation.airports.composable.AirportList
import com.adrc95.iberia.presentation.airports.composable.AirportListSkeleton
import com.adrc95.iberia.presentation.airports.composable.AirportSearchField
import com.adrc95.iberia.presentation.airports.composable.GeoLocationCard
import com.adrc95.iberia.presentation.airports.composable.LocationErrorDialog

@Composable
internal fun SectionTitle(text: String) {
    Text(
        text = text,
        modifier = Modifier.padding(
            horizontal = 20.dp,
            vertical = 4.dp,
        ),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
    )
}
