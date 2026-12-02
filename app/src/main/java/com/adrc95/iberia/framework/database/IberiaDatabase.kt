package com.adrc95.iberia.framework.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.adrc95.iberia.framework.database.dao.RecentFlightDao
import com.adrc95.iberia.framework.database.entity.RecentFlightEntity

@Database(
    entities = [RecentFlightEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class IberiaDatabase : RoomDatabase() {
    abstract fun recentFlightDao(): RecentFlightDao
}
