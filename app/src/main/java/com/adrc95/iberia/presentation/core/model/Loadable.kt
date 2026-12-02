package com.adrc95.iberia.presentation.core.model

import com.adrc95.iberia.domain.exception.AppError

sealed interface Loadable<out T> {
    data object Idle : Loadable<Nothing>

    data object Loading : Loadable<Nothing>

    data class Success<T>(val data: T) : Loadable<T>

    data class Failure(val error: AppError) : Loadable<Nothing>
}
