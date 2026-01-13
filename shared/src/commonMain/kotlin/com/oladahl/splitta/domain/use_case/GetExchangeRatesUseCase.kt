package com.oladahl.splitta.domain.use_case

import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.model.ResponseState
import com.oladahl.splitta.domain.repository.CurrencyRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.seconds

class GetExchangeRatesUseCase(
    private val currencyRepository: CurrencyRepository
) {
    fun execute(): Flow<ResponseState<List<Currency>>> = flow {
        emit(ResponseState.Loading())

        delay(3.seconds)
        print("Fetching new data")
        when (val result = currencyRepository.getLatestExchangeRates()) {
            is NetworkResult.Error -> {
                emit(ResponseState.Error(result.exception.message ?: "Unknown error"))
            }

            is NetworkResult.Success -> {
                emit(ResponseState.Success(result.data))
            }
        }
    }
}