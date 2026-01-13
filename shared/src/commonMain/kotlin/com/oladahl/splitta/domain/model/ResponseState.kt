package com.oladahl.splitta.domain.model

sealed interface ResponseState<out T> {
    data class Success<T>(val data: T) : ResponseState<T>
    data class Error(val message: String) : ResponseState<Nothing>
    data class Loading<T>(val data: T? = null) : ResponseState<T>
}
