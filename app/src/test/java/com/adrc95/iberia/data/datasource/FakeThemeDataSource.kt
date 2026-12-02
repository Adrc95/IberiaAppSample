package com.adrc95.iberia.data.datasource

import com.adrc95.iberia.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeThemeDataSource(initial: ThemeMode = ThemeMode.SYSTEM) : ThemeDataSource {
    private val state = MutableStateFlow(initial)

    override fun themeMode(): Flow<ThemeMode> = state

    override suspend fun setThemeMode(mode: ThemeMode) {
        state.value = mode
    }
}
