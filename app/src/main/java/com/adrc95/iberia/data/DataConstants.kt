package com.adrc95.iberia.data

import java.time.Duration

object DataConstants {
    val AIRPORT_CACHE_TTL: Duration = Duration.ofMinutes(5)
    val FLIGHT_CACHE_TTL: Duration = Duration.ofMinutes(2)
    val FLIGHT_DETAIL_CACHE_TTL: Duration = Duration.ofMinutes(2)
    val LOCATION_CACHE_TTL: Duration = Duration.ofMinutes(5)
    const val LOCATION_ACCURACY = 100
    const val LOCATION_FRESH_MILLIS = 10 * 60 * 1000L
    const val LOCATION_REQUEST_TIMEOUT_MILLIS = 8_000L
    const val DATA_STORE_FILE = "iberia_preferences"
    const val MAX_RECENT_FLIGHTS = 5
    const val THEME_MODE_KEY = "theme_mode"
    const val THEME_MODE_DEFAULT = "system"
    const val ORIGIN_IATA_KEY = "origin_iata"
    const val ORIGIN_NAME_KEY = "origin_name"
    const val ORIGIN_CITY_KEY = "origin_city"
    const val ORIGIN_COUNTRY_KEY = "origin_country"
    const val DESTINATION_IATA_KEY = "destination_iata"
    const val DESTINATION_NAME_KEY = "destination_name"
    const val DESTINATION_CITY_KEY = "destination_city"
    const val DESTINATION_COUNTRY_KEY = "destination_country"
    const val OUTBOUND_DATE_KEY = "outbound_date"
    const val INBOUND_DATE_KEY = "inbound_date"
    const val IS_ROUND_TRIP_KEY = "is_round_trip"
}
