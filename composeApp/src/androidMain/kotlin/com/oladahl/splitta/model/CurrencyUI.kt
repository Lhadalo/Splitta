package com.oladahl.splitta.model

import androidx.annotation.DrawableRes
import com.oladahl.splitta.R
import com.oladahl.splitta.domain.model.Currency
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.util.mapToDrawableResource

data class CurrencyUI(
    val code: String,
    val rate: Double,
    val country: String,
    val flagIcon: Int
) {
    companion object {
        fun forPreview(): CurrencyUI {
            return CurrencyUI(
                code = "AFN",
                rate = 1.0,
                country = "Afghanistan",
                flagIcon = R.drawable.afghanistan
            )
        }
    }
}

fun Currency.mapToCurrencyUI(): CurrencyUI {
    try {
        val currency = CurrencyCode.valueOf(this.code) // This can fail if code is incorrect
        return CurrencyUI(
            code = this.code,
            rate = this.rate,
            country = currency.country,
            flagIcon = currency.flag.mapToDrawableResource()
        )
    } catch (_: Exception) {
        return CurrencyUI.forPreview()
    }
}
