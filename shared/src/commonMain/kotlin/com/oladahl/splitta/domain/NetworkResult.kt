package com.oladahl.splitta.domain

import io.ktor.client.call.body
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse

sealed interface NetworkResult<out T : Any> {
    data class Success<out T : Any>(val data: T) : NetworkResult<T>
    data class Error<out T : Any>(val exception: Exception) : NetworkResult<T>
}

suspend inline fun <reified T : Any> safeExecute(execute: suspend () -> T): NetworkResult<T> {
    return try {
        NetworkResult.Success(execute())
    } catch (exception: Exception) {
        return when (exception) {
            is HttpRequestTimeoutException -> {
                NetworkResult.Error(NetworkException("The request timed out."))
            }

            is NetworkException -> {
                NetworkResult.Error(exception)
            }

            else -> {
                NetworkResult.Error(NetworkException("Something went wrong! Please try again or contact support."))
            }
        }
    }
}

suspend inline fun <reified T : Any> HttpResponse.toBody(): T {
    when (status.value) {
        200 -> return body()
        400 -> throw NetworkException("Check your credentials and try again!")
        401 -> throw NetworkException("Authorization Failed! Try Logging In again.")
        500, 503 -> throw NetworkException("Server Disruption! We are on fixing it.")
        504 -> throw NetworkException("Too much load at this time, try again later!")
        else -> throw NetworkException("Something went wrong! Please try again or contact support.")
    }
}

class NetworkException(message: String) : Exception(message)