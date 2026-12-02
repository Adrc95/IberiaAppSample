package com.adrc95.iberia.framework.datastore.datasource

import com.adrc95.iberia.data.DataConstants
import com.adrc95.iberia.data.datasource.ThemeDataSource
import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.framework.getOrDefault
import com.adrc95.iberia.framework.set
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ThemePreferencesDataSource @Inject constructor(private val preferences: DataStorePreferencesDataSource) : ThemeDataSource {
    override fun themeMode(): Flow<ThemeMode> = preferences.dataStore.data.map { stored ->
        ThemeMode.from(
            stored.getOrDefault(DataConstants.THEME_MODE_KEY, DataConstants.THEME_MODE_DEFAULT),
        )
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        preferences.set(DataConstants.THEME_MODE_KEY, mode.value)
    }
}
