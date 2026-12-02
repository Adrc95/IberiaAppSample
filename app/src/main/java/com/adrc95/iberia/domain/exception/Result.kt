package com.adrc95.iberia.domain.exception

sealed class Result<out R> {
    data class Success<out T>(val data: T) : Result<T>()

    data class Error(val error: AppError) : Result<Nothing>()
}
