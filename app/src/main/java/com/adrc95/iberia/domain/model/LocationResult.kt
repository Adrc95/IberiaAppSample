package com.adrc95.iberia.domain.model

sealed interface LocationResult {
    data class Available(val location: Location) : LocationResult

    data object PermissionDenied : LocationResult

    data object Disabled : LocationResult

    data object Unavailable : LocationResult
}
