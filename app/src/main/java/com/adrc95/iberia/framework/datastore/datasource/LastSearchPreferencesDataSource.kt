package com.adrc95.iberia.framework.datastore.datasource

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.datasource.LastSearchDataSource
import com.adrc95.iberia.domain.model.LastSearch
import com.adrc95.iberia.domain.model.SavedAirport
import com.adrc95.iberia.framework.getOrDefault
import com.adrc95.iberia.framework.set
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LastSearchPreferencesDataSource @Inject constructor(private val preferences: DataStorePreferencesDataSource) : LastSearchDataSource {
    override fun lastSearch(): Flow<LastSearch> = preferences.dataStore.data.map { stored -> stored.toLastSearch() }

    override suspend fun save(search: LastSearch) {
        preferences.dataStore.edit { stored -> stored.save(search) }
    }
}

private fun Preferences.toLastSearch(): LastSearch = LastSearch(
    origin =
    savedAirport(
        iata = getOrDefault(DataConstants.ORIGIN_IATA_KEY, ""),
        name = getOrDefault(DataConstants.ORIGIN_NAME_KEY, ""),
        city = getOrDefault(DataConstants.ORIGIN_CITY_KEY, ""),
        country = getOrDefault(DataConstants.ORIGIN_COUNTRY_KEY, ""),
    ),
    destination =
    savedAirport(
        iata = getOrDefault(DataConstants.DESTINATION_IATA_KEY, ""),
        name = getOrDefault(DataConstants.DESTINATION_NAME_KEY, ""),
        city = getOrDefault(DataConstants.DESTINATION_CITY_KEY, ""),
        country = getOrDefault(DataConstants.DESTINATION_COUNTRY_KEY, ""),
    ),
    outboundDate = getOrDefault(DataConstants.OUTBOUND_DATE_KEY, "").toLocalDateOrNull(),
    inboundDate = getOrDefault(DataConstants.INBOUND_DATE_KEY, "").toLocalDateOrNull(),
    isRoundTrip = getOrDefault(DataConstants.IS_ROUND_TRIP_KEY, true),
)

private fun MutablePreferences.save(search: LastSearch) {
    search.origin?.let { origin ->
        set(DataConstants.ORIGIN_IATA_KEY, origin.iata)
        set(DataConstants.ORIGIN_NAME_KEY, origin.name)
        set(DataConstants.ORIGIN_CITY_KEY, origin.city)
        set(DataConstants.ORIGIN_COUNTRY_KEY, origin.country)
    }
    search.destination?.let { destination ->
        set(DataConstants.DESTINATION_IATA_KEY, destination.iata)
        set(DataConstants.DESTINATION_NAME_KEY, destination.name)
        set(DataConstants.DESTINATION_CITY_KEY, destination.city)
        set(DataConstants.DESTINATION_COUNTRY_KEY, destination.country)
    }
    set(DataConstants.OUTBOUND_DATE_KEY, search.outboundDate?.toString().orEmpty())
    set(DataConstants.INBOUND_DATE_KEY, search.inboundDate?.toString().orEmpty())
    set(DataConstants.IS_ROUND_TRIP_KEY, search.isRoundTrip)
}

private fun savedAirport(
    iata: String,
    name: String,
    city: String,
    country: String,
): SavedAirport? = if (iata.isBlank()) {
    null
} else {
    SavedAirport(iata = iata, name = name, city = city, country = country)
}

private fun String.toLocalDateOrNull(): LocalDate? = if (isBlank()) null else runCatching { LocalDate.parse(this) }.getOrNull()
