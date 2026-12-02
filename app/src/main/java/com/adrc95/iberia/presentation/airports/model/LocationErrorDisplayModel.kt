package com.adrc95.iberia.presentation.airports.model

import androidx.annotation.StringRes
import com.adrc95.iberia.R

enum class LocationErrorDisplayModel(
    @field:StringRes val title: Int,
    @field:StringRes val description: Int,
    @field:StringRes val action: Int,
    val destination: LocationDestination?,
) {
    PermissionDenied(
        title = R.string.location_permission_title,
        description = R.string.location_permission_description,
        action = R.string.action_settings,
        destination = LocationDestination.AppSettings,
    ),
    Disabled(
        title = R.string.location_disabled_title,
        description = R.string.location_disabled_description,
        action = R.string.action_enable,
        destination = LocationDestination.DeviceSettings,
    ),
    Unavailable(
        title = R.string.location_unavailable_title,
        description = R.string.location_unavailable_description,
        action = R.string.action_accept,
        destination = null,
    ),
}

enum class LocationDestination {
    AppSettings,
    DeviceSettings,
}
