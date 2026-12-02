package com.adrc95.iberia.presentation.search.model

import androidx.annotation.StringRes
import com.adrc95.iberia.R

enum class TripTypeDisplayModel(
    @field:StringRes
    val label: Int,
) {
    ROUND_TRIP(R.string.trip_type_round_trip),
    ONE_WAY(R.string.trip_type_one_way),
}
