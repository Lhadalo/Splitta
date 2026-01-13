package com.oladahl.splitta.screens.conversion

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.domain.model.ResponseState
import com.oladahl.splitta.domain.use_case.GetExchangeRatesUseCase
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.model.mapToCurrencyUI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class CurrenciesScreenState(
    val isLoading: Boolean = false,
    val currencies: List<CurrencyUI> = emptyList(),
    val selectedCurrency: CurrencyUI? = null
)

class CurrenciesViewModel(
    private val getExchangeRatesUseCase: GetExchangeRatesUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CurrenciesScreenState())
    val state = _state
        .onStart { loadExchangeRates() }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            CurrenciesScreenState()
        )

    private fun loadExchangeRates() {
        getExchangeRatesUseCase.execute()
            .onEach { responseState ->
                when (responseState) {
                    is ResponseState.Loading -> {
                        _state.emit(CurrenciesScreenState(isLoading = true))
                    }

                    is ResponseState.Error -> {
                        _state.emit(CurrenciesScreenState(isLoading = false))
                        Log.d("ViewModel", "Is Error: ${responseState.message}")
                    }

                    is ResponseState.Success -> {
                        Log.d("ViewModel", "Is Success")
                        Log.d("ViewModel", responseState.data.toString())

                        val currencies = responseState.data
                            .map { it.mapToCurrencyUI() }

                        _state.emit(CurrenciesScreenState(currencies = currencies))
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
}