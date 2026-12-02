package com.adrc95.iberia.domain.exception

sealed class AppError {
    data object Connectivity : AppError()

    data class Server(val code: Int) : AppError()

    data class RateLimited(val retryAfterSeconds: Long?) : AppError()

    data object MissingCredentials : AppError()

    data class Unknown(val message: String) : AppError()
}
