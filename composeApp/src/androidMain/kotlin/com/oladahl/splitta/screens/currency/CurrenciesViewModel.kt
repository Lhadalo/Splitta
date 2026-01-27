package com.oladahl.splitta.screens.currency

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.common.util.mapToDrawableResource
import com.oladahl.splitta.data.local.preferences.AppPreferences
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.domain.model.ResponseState
import com.oladahl.splitta.domain.use_case.GetExchangeRatesUseCase
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.model.mapToCurrencyUI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class CurrenciesState(
    val isLoading: Boolean = false,
    val currencies: List<CurrencyUI> = emptyList(),
    val suggestedCurrencies: List<CurrencyUI> = emptyList(),
    val selectedCurrency: CurrencyUI? = null
)

class CurrenciesViewModel(
    private val getExchangeRatesUseCase: GetExchangeRatesUseCase,
    private val preferences: AppPreferences
) : ViewModel() {
    private val _state = MutableStateFlow(CurrenciesState())

    private val selectedCurrencyCode = preferences.getCurrentCurrencyCodeAsFlow()

    val state = combine(
        _state,
        selectedCurrencyCode
    ) { state, currencyCode ->
        state.copy(selectedCurrency = state.currencies.find { it.code == currencyCode.name })
    }.onStart {
        loadExchangeRates()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        CurrenciesState(
            suggestedCurrencies = listOf(
                CurrencyCode.SEK.mapToCurrencyUI(),
                CurrencyCode.EUR.mapToCurrencyUI(),
                CurrencyCode.CZK.mapToCurrencyUI(),
                CurrencyCode.KRW.mapToCurrencyUI()
            )
        )
    )

    fun selectCurrency(currency: CurrencyUI) {
        preferences.saveCurrentCurrencyCode(currency.code)
    }

    private fun loadExchangeRates() {
        getExchangeRatesUseCase.execute()
            .onEach { responseState ->
                when (responseState) {
                    is ResponseState.Loading -> {
                        _state.emit(CurrenciesState(isLoading = true))
                    }

                    is ResponseState.Error -> {
                        _state.emit(CurrenciesState(isLoading = false))
                        Log.d("ViewModel", "Is Error: ${responseState.message}")
                    }

                    is ResponseState.Success -> {
                        val currencies = responseState.data
                            .map { it.mapToCurrencyUI() }

                        val suggestedCurrencies = listOf<CurrencyUI>()

                        _state.emit(
                            state.value.copy(
                                currencies = currencies,
                            )
                        )
                    }
                }
            }
            .launchIn(viewModelScope)
    }

    fun showDialog(currency: CurrencyUI) {
        _state.update { it.copy(selectedCurrency = currency) }
    }

    fun hideDialog() {
        _state.update { it.copy(selectedCurrency = null) }
    }

    fun CurrencyCode.mapToCurrencyUI(): CurrencyUI {
        return CurrencyUI(
            code = this.name,
            rate = 0.0,
            country = this.country,
            flagIcon = this.flag.mapToDrawableResource()
        )
    }
}