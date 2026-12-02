package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.ThemeRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetThemeModeUseCase @Inject constructor(private val repository: ThemeRepository) {
    operator fun invoke(): Flow<ThemeMode> = repository.themeMode()
}
