package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface ThemeDataSource {
    fun themeMode(): Flow<ThemeMode>
    suspend fun setThemeMode(mode: ThemeMode)
}
