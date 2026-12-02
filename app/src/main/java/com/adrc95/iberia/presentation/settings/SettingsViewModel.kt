package com.adrc95.iberia.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrc95.iberia.domain.usecase.GetThemeModeUseCase
import com.adrc95.iberia.domain.usecase.SetThemeModeUseCase
import com.adrc95.iberia.presentation.core.PresentationConstants.WHILE_SUBSCRIBED_TIMEOUT_MILLIS
import com.adrc95.iberia.presentation.settings.mapper.toDisplayModel
import com.adrc95.iberia.presentation.settings.mapper.toDomain
import com.adrc95.iberia.presentation.settings.model.ThemeModeDisplayModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    getThemeMode: GetThemeModeUseCase,
    private val setThemeMode: SetThemeModeUseCase,
) : ViewModel() {
    val themeMode: StateFlow<ThemeModeDisplayModel> =
        getThemeMode()
            .map { it.toDisplayModel() }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(WHILE_SUBSCRIBED_TIMEOUT_MILLIS),
                initialValue = ThemeModeDisplayModel.System,
            )

    fun onThemeModeSelected(mode: ThemeModeDisplayModel) {
        viewModelScope.launch {
            setThemeMode(mode.toDomain())
        }
    }
}
