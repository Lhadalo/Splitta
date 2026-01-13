package com.oladahl.splitta.data.remote.api

import com.oladahl.splitta.data.remote.dto.ApiResponse
import com.oladahl.splitta.domain.NetworkResult

interface CurrencyApi {
    suspend fun getLatestExchangeRates(): NetworkResult<ApiResponse>
}