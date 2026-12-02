package com.adrc95.iberia.presentation.airports.mapper

import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.presentation.airports.model.LocationErrorDisplayModel

internal fun LocationResult.toErrorDisplayModel(): LocationErrorDisplayModel = when (this) {
    LocationResult.PermissionDenied -> LocationErrorDisplayModel.PermissionDenied
    LocationResult.Disabled -> LocationErrorDisplayModel.Disabled
    LocationResult.Unavailable -> LocationErrorDisplayModel.Unavailable
    is LocationResult.Available -> error("Available no es un error de ubicación")
}
