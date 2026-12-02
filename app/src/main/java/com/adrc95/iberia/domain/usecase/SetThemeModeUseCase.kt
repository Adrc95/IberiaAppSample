package com.adrc95.iberia.domain.usecase

import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.domain.repository.ThemeRepository
import javax.inject.Inject

class SetThemeModeUseCase @Inject constructor(private val repository: ThemeRepository) {
    suspend operator fun invoke(mode: ThemeMode) = repository.setThemeMode(mode)
}
