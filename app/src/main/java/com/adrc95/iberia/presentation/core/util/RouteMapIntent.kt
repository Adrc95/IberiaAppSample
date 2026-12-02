package com.adrc95.iberia.presentation.core.util

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import com.adrc95.iberia.presentation.core.PresentationConstants.MAPS_API_VERSION
import com.adrc95.iberia.presentation.core.PresentationConstants.MAPS_DIRECTIONS_URL

fun Context.openRoute(
    destinationLatitude: Double,
    destinationLongitude: Double,
    originLatitude: Double? = null,
    originLongitude: Double? = null,
) {
    val destination = "$destinationLatitude,$destinationLongitude"
    val uri = if (originLatitude != null && originLongitude != null) {
        MAPS_DIRECTIONS_URL.toUri()
            .buildUpon()
            .appendQueryParameter("api", MAPS_API_VERSION)
            .appendQueryParameter("origin", "$originLatitude,$originLongitude")
            .appendQueryParameter("destination", destination)
            .build()
    } else {
        "geo:$destination".toUri()
            .buildUpon()
            .appendQueryParameter("q", destination)
            .build()
    }
    runCatching {
        startActivity(Intent(Intent.ACTION_VIEW, uri))
    }
}
