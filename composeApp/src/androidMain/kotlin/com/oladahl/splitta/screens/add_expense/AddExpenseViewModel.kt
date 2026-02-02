package com.oladahl.splitta.screens.add_expense

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import com.oladahl.splitta.data.local.preferences.AppPreferences
import com.oladahl.splitta.domain.model.CurrencyCode
import com.oladahl.splitta.model.CurrencyUI
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import com.oladahl.splitta.util.AppLogger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AddExpenseState(
    val title: TextFieldState = TextFieldState(),
    val titleError: String? = null,
    val amount: TextFieldState = TextFieldState(),
    val amountError: String? = null,
    val selectedCurrencyCode: CurrencyCode = CurrencyCode.Default,
    val isPresentingCurrencies: Boolean = false,
)

sealed interface AddExpenseAction {
    object OnAddExpenseClick : AddExpenseAction
    object OnDismissRequest : AddExpenseAction
    object OnCurrencyClick : AddExpenseAction

    data class OnCurrencySelected(val currency: CurrencyUI) : AddExpenseAction
    object OnSenderClick : AddExpenseAction
    object OnRecipientsClick : AddExpenseAction
}

class AddExpenseViewModel(
    private val preferences: AppPreferences,
    private val navigator: Navigator<Route>,
) : ViewModel() {
    private val _state = MutableStateFlow(
        AddExpenseState(
            selectedCurrencyCode = preferences.getCurrentCurrencyCode(),
        )
    )
    val state = _state.asStateFlow()

    fun handleAction(action: AddExpenseAction) {
        when (action) {
            AddExpenseAction.OnAddExpenseClick -> {


                AppLogger.testHej("Add expense was clicked!")
            }

            AddExpenseAction.OnDismissRequest -> {
                _state.value = _state.value.copy(isPresentingCurrencies = false)
            }

            AddExpenseAction.OnCurrencyClick -> {
                _state.value = _state.value.copy(isPresentingCurrencies = true)
            }

            AddExpenseAction.OnSenderClick -> {

            }

            AddExpenseAction.OnRecipientsClick -> {

            }

            is AddExpenseAction.OnCurrencySelected -> {
                val currencyCode = CurrencyCode.valueOf(action.currency.code)
                _state.value = _state.value.copy(
                    selectedCurrencyCode = currencyCode,
                    isPresentingCurrencies = false
                )

            }
        }
    }
}