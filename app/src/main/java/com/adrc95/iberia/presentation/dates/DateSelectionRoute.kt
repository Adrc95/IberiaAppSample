package com.adrc95.iberia.presentation.dates

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.time.LocalDate

@Composable
fun DateSelectionRoute(
    viewModel: DataSelectionViewModel = hiltViewModel(),
    onConfirm: (start: LocalDate?, end: LocalDate?, isOneWay: Boolean) -> Unit,
    onBack: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    DateSelectionScreen(
        state = state,
        onBack = onBack,
        onDayClick = viewModel::onDayClick,
        onConfirm = { onConfirm(state.startDate, state.endDate, state.isOneWay) },
    )
}
