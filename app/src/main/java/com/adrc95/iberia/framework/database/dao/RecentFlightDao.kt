package com.adrc95.iberia.framework.database.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_FLIGHT_DATE
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_NUMBER
import com.adrc95.iberia.framework.database.DatabaseConstants.COLUMN_QUERIED_AT
import com.adrc95.iberia.framework.database.DatabaseConstants.TABLE_RECENT_FLIGHTS
import com.adrc95.iberia.framework.database.entity.RecentFlightEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecentFlightDao {
    @Query("SELECT * FROM $TABLE_RECENT_FLIGHTS ORDER BY $COLUMN_QUERIED_AT DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<RecentFlightEntity>>

    @Upsert
    suspend fun upsert(flight: RecentFlightEntity)

    @Query(
        "DELETE FROM $TABLE_RECENT_FLIGHTS " +
            "WHERE $COLUMN_NUMBER || '|' || $COLUMN_FLIGHT_DATE NOT IN " +
            "(SELECT $COLUMN_NUMBER || '|' || $COLUMN_FLIGHT_DATE FROM $TABLE_RECENT_FLIGHTS " +
            "ORDER BY $COLUMN_QUERIED_AT DESC LIMIT :limit)",
    )
    suspend fun trim(limit: Int)

    @Query("DELETE FROM $TABLE_RECENT_FLIGHTS WHERE $COLUMN_NUMBER = :number AND $COLUMN_FLIGHT_DATE = :flightDate")
    suspend fun delete(
        number: String,
        flightDate: String,
    )
}
