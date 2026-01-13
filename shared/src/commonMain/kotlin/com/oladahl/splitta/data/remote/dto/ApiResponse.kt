package com.oladahl.splitta.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse(
    val meta: MetaDataDto,
    val data: Map<String, CurrencyDto>
)