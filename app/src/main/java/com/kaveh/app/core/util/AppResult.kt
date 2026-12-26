package com.kaveh.app.core.util

sealed interface AppError {
    data class InsufficientStock(
        val stage: String,
        val availableQuantity: Double,
        val requestedQuantity: Double
    ) : AppError

    data class InvalidCalculation(val message: String) : AppError
    data class RecordNotFound(val entityName: String, val id: Long) : AppError
    data class NegativeAmount(val fieldName: String, val amount: Long) : AppError
    data class DatabaseError(val throwable: Throwable) : AppError
    data class GenericError(val message: String) : AppError
}

sealed interface AppResult<out T> {
    data class Success<out T>(val data: T) : AppResult<T>
    data class Error(val error: AppError) : AppResult<Nothing>
}

inline fun <T, R> AppResult<T>.map(transform: (T) -> R): AppResult<R> {
    return when (this) {
        is AppResult.Success -> AppResult.Success(transform(data))
        is AppResult.Error -> this
    }
}
