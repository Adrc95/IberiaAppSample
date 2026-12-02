package com.adrc95.iberia.presentation.dates

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.domain.model.TripDates
import com.adrc95.iberia.domain.usecase.GetLastSearchUseCase
import com.adrc95.iberia.domain.usecase.ResolveTripDatesUseCase
import com.adrc95.iberia.domain.usecase.SelectTripDateUseCase
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class DataSelectionViewModel @Inject constructor(
    getLastSearch: GetLastSearchUseCase,
    private val resolveTripDates: ResolveTripDatesUseCase,
    private val selectTripDate: SelectTripDateUseCase,
) : ViewModel() {
    private val selection = MutableStateFlow<TripDates?>(null)

    val uiState: StateFlow<DateSelectionUiState> =
        combine(getLastSearch(), selection) { saved, picked ->
            val dates = resolveTripDates(saved, picked)

            DateSelectionUiState(
                isOneWay = saved.isRoundTrip.not(),
                startDate = dates.start,
                endDate = dates.end,
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
            initialValue = DateSelectionUiState(),
        )

    fun onDayClick(date: LocalDate) {
        val current = uiState.value
        selection.value =
            selectTripDate(
                current = TripDates(start = current.startDate, end = current.endDate),
                date = date,
                isRoundTrip = !current.isOneWay,
            )
    }

    data class DateSelectionUiState(
        val today: LocalDate = LocalDate.now(),
        val isOneWay: Boolean = false,
        val startDate: LocalDate? = null,
        val endDate: LocalDate? = null,
        val visibleMonths: Int = 12,
    )
}
