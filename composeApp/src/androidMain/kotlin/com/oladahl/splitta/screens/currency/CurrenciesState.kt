package com.oladahl.splitta.screens.currency

import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.model.CurrencyUI

data class CurrenciesState(
    val isLoading: Boolean = false,
    val currencies: List<CurrencyUI> = emptyList(),
    val suggestedCurrencies: List<CurrencyUI> = emptyList(),
    val selectedCurrencyCode: CurrencyCode = CurrencyCode.Default
)