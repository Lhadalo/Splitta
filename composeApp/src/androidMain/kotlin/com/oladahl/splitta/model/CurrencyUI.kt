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
    @field:DrawableRes val flagIcon: Int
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
    // TODO: Can fail if code is incorrect
    val currency = CurrencyCode.valueOf(this.code)

    return CurrencyUI(
        code = this.code,
        rate = this.rate,
        country = currency.country,
        flagIcon = currency.flag.mapToDrawableResource()
    )
}
