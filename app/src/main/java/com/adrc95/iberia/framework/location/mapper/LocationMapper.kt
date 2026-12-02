package com.adrc95.iberia.framework.location.mapper

import android.location.Location as AndroidLocation
import com.adrc95.iberia.domain.model.Location

fun AndroidLocation.toDomain(): Location = Location(
    latitude = latitude,
    longitude = longitude,
)
