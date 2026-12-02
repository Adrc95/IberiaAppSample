package com.adrc95.iberia.data.model

import com.adrc95.iberia.data.DataConstants.LOCATION_ACCURACY
import kotlin.math.roundToInt

internal data class CoordinatesKey(
    val latitude: Int,
    val longitude: Int,
) {
    constructor(latitude: Double, longitude: Double) : this(
        latitude = (latitude * LOCATION_ACCURACY).roundToInt(),
        longitude = (longitude * LOCATION_ACCURACY).roundToInt(),
    )
}
