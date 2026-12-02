package com.adrc95.iberia.presentation.settings.model

import androidx.annotation.StringRes
import com.adrc95.iberia.R

enum class ThemeModeDisplayModel(
    @field:StringRes val label: Int,
    @field:StringRes val description: Int,
) {
    System(R.string.theme_system, R.string.theme_system_description),
    Light(R.string.theme_light, R.string.theme_light_description),
    Dark(R.string.theme_dark, R.string.theme_dark_description),
}
