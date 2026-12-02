package com.adrc95.iberia.presentation.search.model

import java.time.LocalDate

data class RecentFlightDisplayModel(
    val number: String,
    val date: LocalDate,
    val route: String,
    val schedule: String,
    val aircraftModel: String,
)
