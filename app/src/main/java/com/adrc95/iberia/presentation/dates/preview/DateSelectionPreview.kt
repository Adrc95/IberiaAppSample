package com.adrc95.iberia.presentation.dates.preview

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.adrc95.iberia.presentation.dates.DataSelectionViewModel
import com.adrc95.iberia.presentation.dates.DateSelectionScreen
import com.adrc95.iberia.presentation.ui.theme.IberiaAppSampleTheme
import java.time.LocalDate

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DateSelectionPreview() {
    IberiaAppSampleTheme(darkTheme = false) {
        DateSelectionScreen(
            state =
            DataSelectionViewModel.DateSelectionUiState(
                startDate = LocalDate.of(2026, 12, 3),
                endDate = LocalDate.of(2026, 12, 7),
            ),
            onBack = {},
            onDayClick = {},
            onConfirm = {},
        )
    }
}
