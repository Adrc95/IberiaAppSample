package com.adrc95.iberia.presentation.settings.mapper

import com.adrc95.iberia.domain.model.ThemeMode
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel

fun ThemeMode.toDisplayModel(): ThemeModeDisplayModel = when (this) {
    ThemeMode.LIGHT -> ThemeModeDisplayModel.Light
    ThemeMode.DARK -> ThemeModeDisplayModel.Dark
    ThemeMode.SYSTEM -> ThemeModeDisplayModel.System
}

fun ThemeModeDisplayModel.toDomain(): ThemeMode = when (this) {
    ThemeModeDisplayModel.Light -> ThemeMode.LIGHT
    ThemeModeDisplayModel.Dark -> ThemeMode.DARK
    ThemeModeDisplayModel.System -> ThemeMode.SYSTEM
}
