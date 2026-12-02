package com.adrc95.iberia.data.repository

import com.adrc95.iberia.data.datasource.ThemeDataSource
import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.ThemeRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class ThemeRepositoryImpl @Inject constructor(private val dataSource: ThemeDataSource) : ThemeRepository {
    override fun themeMode(): Flow<ThemeMode> = dataSource.themeMode()

    override suspend fun setThemeMode(mode: ThemeMode) = dataSource.setThemeMode(mode)
}
