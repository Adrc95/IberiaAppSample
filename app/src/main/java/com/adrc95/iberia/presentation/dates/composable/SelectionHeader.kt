package com.adrc95.iberia.presentation.dates.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.util.longDate
import com.adrc95.iberia.presentation.core.util.shortDate
import com.adrc95.iberia.presentation.core.util.weekdayLetter
import com.adrc95.iberia.presentation.dates.DataSelectionViewModel
import com.adrc95.iberia.presentation.ui.theme.AppShapes
import java.time.DayOfWeek
import java.time.LocalDate

@Composable
internal fun SelectionHeader(
    state: DataSelectionViewModel.DateSelectionUiState,
    weekDays: List<DayOfWeek>,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DateBox(
                    label = stringResource(id = R.string.dates_outbound),
                    date = state.startDate,
                    isSecondary = true,
                    icon = {
                        Icon(
                            imageVector = Icons.Filled.FlightTakeoff,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.secondary,
                        )
                    },
                    modifier = Modifier.weight(1f),
                )
                DateBox(
                    label = stringResource(if (state.isOneWay) R.string.dates_no_return else R.string.dates_return),
                    date = if (state.isOneWay) null else state.endDate ?: state.startDate,
                    placeholder = if (state.isOneWay) "—" else null,
                    isSecondary = false,
                    enabled = !state.isOneWay,
                    icon = {
                        Icon(
                            imageVector = Icons.Filled.FlightLand,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    },
                    modifier = Modifier.weight(1f),
                )
            }
            WeekdayRow(weekDays = weekDays)
        }
    }
}

@Composable
private fun WeekdayRow(weekDays: List<DayOfWeek>) {
    Row(
        modifier =
        Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
    ) {
        weekDays.forEach { dayOfWeek ->
            val isWeekend = dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY
            Text(
                text = dayOfWeek.weekdayLetter(),
                modifier = Modifier.weight(1f),
                fontSize = 10.sp,
                lineHeight = 12.sp,
                letterSpacing = 0.5.sp,
                fontWeight = if (isWeekend) FontWeight.Bold else FontWeight.SemiBold,
                color =
                if (isWeekend) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                },
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun DateBox(
    modifier: Modifier = Modifier,
    label: String,
    date: LocalDate?,
    isSecondary: Boolean,
    icon: @Composable () -> Unit,
    placeholder: String? = null,
    enabled: Boolean = true,
) {
    Surface(
        modifier = modifier.alpha(if (enabled) 1f else 0.4f),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = AppShapes.medium,
        shadowElevation = 2.dp,
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = label.uppercase(),
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    letterSpacing = 0.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color =
                    if (isSecondary) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
                icon()
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = date?.shortDate() ?: placeholder ?: "—",
                style =
                MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 22.sp,
                    lineHeight = 28.sp,
                    fontWeight = FontWeight.SemiBold,
                ),
                color =
                if (date == null) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.primary
                },
            )
            Text(
                text = date?.longDate() ?: stringResource(id = R.string.dates_no_date),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
