package com.oladahl.splitta.data.remote.dto

import com.oladahl.splitta.domain.model.Currency
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrencyDto(
    @SerialName("code")
    val code: String,

    @SerialName("value")
    val value: Double
)

fun CurrencyDto.toCurrency(): Currency {
    return Currency(
        code = code,
        rate = value
    )
}
