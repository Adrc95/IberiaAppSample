package com.adrc95.iberia.presentation.dates

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.adrc95.iberia.R
import com.adrc95.iberia.presentation.core.composable.AppToolbar
import com.adrc95.iberia.presentation.dates.DataSelectionViewModel.DateSelectionUiState
import com.adrc95.iberia.presentation.dates.composable.DateConfirmBar
import com.adrc95.iberia.presentation.dates.composable.DayCell
import com.adrc95.iberia.presentation.dates.composable.MonthTitle
import com.adrc95.iberia.presentation.dates.composable.SelectionHeader
import com.kizitonwose.calendar.compose.VerticalCalendar
import com.kizitonwose.calendar.compose.rememberCalendarState
import com.kizitonwose.calendar.core.daysOfWeek
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun DateSelectionScreen(
    modifier: Modifier = Modifier,
    state: DateSelectionUiState,
    onBack: () -> Unit,
    onDayClick: (LocalDate) -> Unit,
    onConfirm: () -> Unit,
) {
    val startMonth = remember(state.today) { YearMonth.from(state.today) }
    val endMonth =
        remember(state.today, state.visibleMonths) {
            startMonth.plusMonths((state.visibleMonths - 1).toLong())
        }
    val calendarState =
        rememberCalendarState(
            startMonth = startMonth,
            endMonth = endMonth,
            firstVisibleMonth = startMonth,
            firstDayOfWeek = DayOfWeek.MONDAY,
        )

    val weekDays =
        remember(calendarState.firstDayOfWeek) {
            daysOfWeek(calendarState.firstDayOfWeek)
        }

    Scaffold(
        modifier = modifier,
        topBar = {
            AppToolbar(
                title = stringResource(id = R.string.dates_title),
                centerAligned = false,
                showDivider = false,
                onBackClick = onBack,
            )
        },
        bottomBar = {
            DateConfirmBar(state = state, onConfirm = onConfirm)
        },
    ) { innerPadding ->
        Column(
            modifier =
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            SelectionHeader(
                state = state,
                weekDays = weekDays,
            )
            VerticalCalendar(
                state = calendarState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                monthHeader = { month ->
                    MonthTitle(
                        modifier =
                        Modifier
                            .padding(
                                horizontal = 20.dp,
                                vertical = 8.dp,
                            ),
                        yearMonth = month.yearMonth,
                    )
                },
                dayContent = { day ->
                    DayCell(
                        day = day,
                        state = state,
                        onClick = { onDayClick(day.date) },
                    )
                },
            )
        }
    }
}
