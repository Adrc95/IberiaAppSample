package com.adrc95.iberia.framework.database.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_AIRCRAFT_MODEL
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_AIRLINE
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_DEPARTURE_TIME
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_DESTINATION_CITY
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_DESTINATION_IATA
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_FLIGHT_DATE
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_NUMBER
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_ORIGIN_CITY
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_ORIGIN_IATA
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_QUERIED_AT
import com.adrc95.iberia.framework.database.DatabaseConstants.TABLE_RECENT_FLIGHTS

@Entity(
    tableName = TABLE_RECENT_FLIGHTS,
    primaryKeys = [COLUMN_NUMBER, COLUMN_FLIGHT_DATE],
)
data class RecentFlightEntity(
    @ColumnInfo(name = COLUMN_NUMBER)
    val number: String,
    @ColumnInfo(name = COLUMN_FLIGHT_DATE)
    val flightDate: String,
    @ColumnInfo(name = COLUMN_AIRLINE)
    val airline: String,
    @ColumnInfo(name = COLUMN_AIRCRAFT_MODEL)
    val aircraftModel: String?,
    @ColumnInfo(name = COLUMN_ORIGIN_IATA)
    val originIata: String,
    @ColumnInfo(name = COLUMN_ORIGIN_CITY)
    val originCity: String?,
    @ColumnInfo(name = COLUMN_DESTINATION_IATA)
    val destinationIata: String,
    @ColumnInfo(name = COLUMN_DESTINATION_CITY)
    val destinationCity: String?,
    @ColumnInfo(name = COLUMN_DEPARTURE_TIME)
    val departureTime: String?,
    @ColumnInfo(name = COLUMN_QUERIED_AT)
    val queriedAt: Long,
)
