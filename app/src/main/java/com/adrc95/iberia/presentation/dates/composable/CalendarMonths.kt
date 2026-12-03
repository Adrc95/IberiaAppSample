package com.adrc95.iberia.presentation.dates.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.util.monthName
import com.adrc95.iberia.presentation.dates.DataSelectionViewModel.DateSelectionUiState
import com.kizitonwose.calendar.core.CalendarDay
import com.kizitonwose.calendar.core.DayPosition
import java.time.YearMonth

@Composable
internal fun MonthTitle(
    modifier: Modifier = Modifier,
    yearMonth: YearMonth,
) {
    Text(
        text = stringResource(id = R.string.dates_month_year, yearMonth.monthName(), yearMonth.year),
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.primary,
    )
}

@Composable
internal fun DayCell(
    modifier: Modifier = Modifier,
    day: CalendarDay,
    state: DateSelectionUiState,
    onClick: () -> Unit,
) {
    if (day.position != DayPosition.MonthDate) {
        Box(
            modifier =
            modifier
                .fillMaxWidth()
                .height(56.dp),
        )
        return
    }

    val date = day.date
    val isPast = date.isBefore(state.today)
    val start = state.startDate
    val end = state.endDate
    val hasRange = !state.isOneWay && start != null && end != null && start != end
    val isStart = date == start
    val isEnd = end != null && date == end
    val isSelected = isStart || (isEnd && !state.isOneWay)
    val isInRange = hasRange && date.isAfter(start) && date.isBefore(end)
    val rangeColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.18f)

    Box(
        modifier =
        modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(
                enabled = !isPast,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (isInRange) {
            Box(
                modifier =
                Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .background(rangeColor),
            )
        }
        if (isSelected && hasRange) {
            val alignment = if (isStart) Alignment.CenterEnd else Alignment.CenterStart
            Box(
                modifier =
                Modifier
                    .align(alignment)
                    .fillMaxWidth(0.5f)
                    .height(48.dp)
                    .background(rangeColor),
            )
        }
        Box(
            modifier =
            Modifier
                .size(width = 44.dp, height = 48.dp)
                .background(
                    color = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent,
                    shape = RoundedCornerShape(12.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = date.dayOfMonth.toString(),
                        fontSize = 16.sp,
                        lineHeight = 20.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color =
                        when {
                            isSelected -> MaterialTheme.colorScheme.onSecondaryContainer
                            isPast -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.38f)
                            else -> MaterialTheme.colorScheme.primary
                        },
                    )
                }
            }
        }
    }
}
