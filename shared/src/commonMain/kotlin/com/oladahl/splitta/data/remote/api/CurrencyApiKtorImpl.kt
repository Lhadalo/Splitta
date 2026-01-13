package com.oladahl.splitta.data.remote.api

import com.oladahl.splitta.data.remote.dto.ApiResponse
import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.safeExecute
import com.oladahl.splitta.domain.toBody
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class CurrencyApiKtorImpl(private val httpClient: HttpClient) : CurrencyApi {
    companion object {
        private const val ENDPOINT_LATEST_EXCHANGE_RATES = "https://api.currencyapi.com/v3/latest"
    }

    override suspend fun getLatestExchangeRates(): NetworkResult<ApiResponse> {
        return safeExecute {
            val response = httpClient.get(ENDPOINT_LATEST_EXCHANGE_RATES)
            return@safeExecute response.toBody()
        }
    }
}