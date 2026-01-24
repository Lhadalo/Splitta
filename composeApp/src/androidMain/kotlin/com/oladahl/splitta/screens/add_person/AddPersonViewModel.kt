package com.oladahl.splitta.screens.add_person

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.R
import com.oladahl.splitta.common.extension.textAsFlow
import com.oladahl.splitta.common.extension.textAsString
import com.oladahl.splitta.common.util.UiText
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.use_case.AddPersonUseCase
import com.oladahl.splitta.domain.util.PersonAlreadyExistsException
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update

sealed interface AddPersonEvent {
    data object OnPersonAdded : AddPersonEvent
}

class AddPersonViewModel(
    private val addPersonUseCase: AddPersonUseCase,
    private val navigator: Navigator<Route>
) : ViewModel() {
    private val _state = MutableStateFlow(AddPersonState())
    val state = _state.asStateFlow()

    private val _event = Channel<AddPersonEvent>()
    val event = _event.receiveAsFlow()

    init {
        observeTextInputs()
    }

    fun handleOnAddPerson() {
        val firstName = state.value.firstName.textAsString()
        val lastName = state.value.lastName.textAsString()
        val balance = state.value.balance.textAsString().toDoubleOrNull()

        val firstNameError =
            if (firstName.isBlank()) UiText.Resource(R.string.error_first_name_empty) else null

        val lastNameError =
            if (lastName.isBlank()) UiText.Resource(R.string.error_first_name_empty) else null

        if (firstNameError != null || lastNameError != null) {
            _state.value = state.value.copy(
                firstNameError = firstNameError,
                lastNameError = lastNameError
            )
            return
        }

        performAddPerson(firstName, lastName, balance)
    }

    private fun performAddPerson(firstName: String, lastName: String, balance: Double?) {
        try {
            val person = Person(
                firstName = firstName,
                lastName = lastName,
                balance = balance ?: 0.0
            )

            addPersonUseCase.execute(person)
            navigator.navigateBack()
        } catch (e: PersonAlreadyExistsException) {
            Log.d("ViewModel", "Person already exists")
        } catch (e: Exception) {
            Log.d("ViewModel", "Something went wrong")
        }
    }

    private fun observeTextInputs() {
        state.value.firstName.textAsFlow()
            .onEach { firstName ->
                if (state.value.firstNameError != null) {
                    _state.update {
                        it.copy(firstNameError = null)
                    }
                }
            }
            .launchIn(viewModelScope)

        state.value.lastName.textAsFlow()
            .onEach { lastName ->
                if (state.value.lastNameError != null) {
                    _state.update {
                        it.copy(lastNameError = null)
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}