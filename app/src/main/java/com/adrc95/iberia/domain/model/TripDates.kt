package com.adrc95.iberia.domain.model

import java.time.LocalDate

data class TripDates(
    val start: LocalDate? = null,
    val end: LocalDate? = null,
)
