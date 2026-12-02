package com.adrc95.iberia.framework.location.datasource

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location as AndroidLocation
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.Looper
import androidx.core.content.ContextCompat
import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.datasource.LocationDataSource
import com.adrc95.iberia.domain.model.LocationResult
import com.adrc95.iberia.framework.location.mapper.toDomain
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

@SuppressLint("MissingPermission")
@Singleton
class LocationDataSourceImpl @Inject constructor(@ApplicationContext private val context: Context) : LocationDataSource {
    override suspend fun currentLocation(): LocationResult = withContext(Dispatchers.IO) {
        if (!hasLocationPermission()) return@withContext LocationResult.PermissionDenied
        val manager =
            context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
                ?: return@withContext LocationResult.Disabled
        val providers = availableProviders(manager)
        if (providers.isEmpty()) return@withContext LocationResult.Disabled
        val lastKnown = lastKnownLocation(manager, providers)
        if (lastKnown != null && System.currentTimeMillis() - lastKnown.time <= DataConstants.LOCATION_FRESH_MILLIS) {
            return@withContext LocationResult.Available(lastKnown.toDomain())
        }
        val fresh =
            withTimeoutOrNull(DataConstants.LOCATION_REQUEST_TIMEOUT_MILLIS.milliseconds) {
                requestSingleLocation(manager, providers.first())
            }
        (fresh ?: lastKnown)?.let { LocationResult.Available(it.toDomain()) }
            ?: LocationResult.Unavailable
    }

    private fun lastKnownLocation(
        manager: LocationManager,
        providers: List<String>,
    ): AndroidLocation? = providers
        .mapNotNull { provider -> runCatching { manager.getLastKnownLocation(provider) }.getOrNull() }
        .maxByOrNull { it.time }

    private suspend fun requestSingleLocation(
        manager: LocationManager,
        provider: String,
    ): AndroidLocation? = suspendCancellableCoroutine { continuation ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            manager.getCurrentLocation(provider, null, context.mainExecutor) { location ->
                if (continuation.isActive) continuation.resume(location)
            }
        } else {
            val listener =
                LocationListener { location ->
                    if (continuation.isActive) continuation.resume(location)
                }
            @Suppress("DEPRECATION")
            manager.requestSingleUpdate(provider, listener, Looper.getMainLooper())
            continuation.invokeOnCancellation {
                runCatching { manager.removeUpdates(listener) }
            }
        }
    }

    private fun availableProviders(manager: LocationManager): List<String> =
        listOf(LocationManager.NETWORK_PROVIDER, LocationManager.GPS_PROVIDER)
            .filter { provider -> runCatching { manager.isProviderEnabled(provider) }.getOrDefault(false) }

    private fun hasLocationPermission(): Boolean = ContextCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_COARSE_LOCATION,
    ) == PackageManager.PERMISSION_GRANTED
}
