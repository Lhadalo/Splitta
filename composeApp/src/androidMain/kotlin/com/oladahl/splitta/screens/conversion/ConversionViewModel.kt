package com.oladahl.splitta.screens.conversion

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.domain.model.ResponseState
import com.oladahl.splitta.domain.use_case.GetExchangeRatesUseCase
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class ConversionViewModel(
    private val getExchangeRatesUseCase: GetExchangeRatesUseCase
) : ViewModel() {

    fun loadExchangeRates() {
        getExchangeRatesUseCase.execute()
            .onEach { state ->
                when (state) {
                    is ResponseState.Loading -> {
                        Log.d("ViewModel", "Is Loading")
                    }

                    is ResponseState.Error -> {
                        Log.d("ViewModel", "Is Error: ${state.message}")
                    }

                    is ResponseState.Success -> {
                        Log.d("ViewModel", "Is Success")
                        Log.d("ViewModel", state.data.toString())
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}