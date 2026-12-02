package com.adrc95.iberia.presentation.flights.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlightLand
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrc95.iberia.R
import com.adrc95.iberia.domain.model.FlightLegType
import com.adrc95.iberia.presentation.ui.theme.AppShapes

@Composable
fun RouteTabs(
    modifier: Modifier = Modifier,
    originIata: String,
    destinationIata: String,
    dateLabel: String,
    returnDateLabel: String,
    selected: FlightLegType,
    hasReturn: Boolean,
    onSelect: (FlightLegType) -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = AppShapes.medium,
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            RouteTab(
                title = stringResource(id = R.string.flights_leg_outbound, originIata, destinationIata),
                subtitle = dateLabel,
                icon = Icons.Filled.FlightTakeoff,
                isSelected = selected == FlightLegType.Outbound,
                enabled = true,
                modifier = Modifier.weight(1f),
                onClick = { onSelect(FlightLegType.Outbound) },
            )
            RouteTab(
                title = stringResource(id = R.string.flights_leg_return, destinationIata, originIata),
                subtitle = returnDateLabel,
                icon = Icons.Filled.FlightLand,
                isSelected = selected == FlightLegType.Return,
                enabled = hasReturn,
                modifier = Modifier.weight(1f),
                onClick = { onSelect(FlightLegType.Return) },
            )
        }
    }
}

@Composable
private fun RouteTab(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val content =
        if (isSelected) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        }

    Surface(
        modifier = modifier.alpha(if (enabled) 1f else 0.4f),
        color =
        if (isSelected) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        shape = AppShapes.small,
        shadowElevation = if (isSelected) 2.dp else 0.dp,
        enabled = enabled,
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp),
                    tint = content,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                    color = content,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = content,
                maxLines = 1,
            )
        }
    }
}
