package com.adrc95.iberia.domain.model

import java.time.LocalDate

data class LastSearch(
    val origin: SavedAirport? = null,
    val destination: SavedAirport? = null,
    val outboundDate: LocalDate? = null,
    val inboundDate: LocalDate? = null,
    val isRoundTrip: Boolean = true,
)
