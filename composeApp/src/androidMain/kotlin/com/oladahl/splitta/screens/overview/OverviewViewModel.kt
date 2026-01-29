package com.oladahl.splitta.screens.overview

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarResult
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.CurrencyRepository
import com.oladahl.splitta.domain.repository.PersonsRepository
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.Route.EditPerson
import com.oladahl.splitta.navigation.navigator.Navigator
import com.oladahl.splitta.util.AppLogger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OverviewViewModel(
    private val personsRepository: PersonsRepository,
    private val currencyRepository: CurrencyRepository,
    private val navigator: Navigator<Route>
) : ViewModel() {
    private var editPerson: Person? = null

    private val _state = MutableStateFlow(OverviewState())
    val state = _state
        .onStart {
            observePersons()
            refreshCurrencies()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = OverviewState()
        )

    fun handleAction(action: OverviewScreenAction) {
        when (action) {
            OverviewScreenAction.OnFabClick -> {
                navigator.navigateTo(Route.AddExpense)
            }

            is OverviewScreenAction.OnPersonClick -> {
                AppLogger.testHej("Person clicked: ${action.person}")
            }

            is OverviewScreenAction.OnPersonLongClick -> {
                showEditPersonDialog(action.person)
            }

            OverviewScreenAction.OnDismissRequest -> {
                handleDismissActions()
            }

            is OverviewScreenAction.OnPersonDelete -> {
                handleOnPersonDelete()
            }

            is OverviewScreenAction.OnPersonEdit -> {
                handleOnPersonEdit()
            }

            OverviewScreenAction.OnChangeCurrency -> {
                _state.value = _state.value.copy(isPresentingCurrencies = true)
            }

            OverviewScreenAction.OnContextMenuClick -> {
                _state.value = _state.value.copy(isPresentingContextMenu = true)
            }

            is OverviewScreenAction.OnContextMenuOptionClick -> {
                handleOnContextMenuOptionClick(action.option)
            }
        }
    }

    private fun handleOnPersonDelete() {
        viewModelScope.launch {
            _state.emit(
                state.value.copy(
                    isPresentingEditPerson = false,
                    isPresentingPersonDeleted = true
                )
            )

            val personToDelete = editPerson ?: return@launch
            personsRepository.deletePerson(personToDelete)

            // Wait for result delay
            val result = state.value.snackbarHostState.showSnackbar(
                message = "${personToDelete.fullName} deleted.",
                actionLabel = "Undo",
                duration = SnackbarDuration.Long
            )

            // Handle result
            when (result) {
                SnackbarResult.ActionPerformed -> {
                    // Restore person to database
                    personsRepository.addPerson(personToDelete)
                }

                SnackbarResult.Dismissed -> {
                    // Do nothing
                }
            }

            // Clear state
            editPerson = null
        }
    }

    private fun handleOnPersonEdit() {
        val personToEdit = editPerson ?: return
        navigator.navigateTo(EditPerson(personToEdit.id))
        _state.value = _state.value.copy(isPresentingEditPerson = false)
    }

    private fun handleOnContextMenuOptionClick(option: ContextMenuOption) {
        _state.value = _state.value.copy(isPresentingContextMenu = false)
        when (option) {
            ContextMenuOption.ADD_MEMBER -> {
                navigator.navigateTo(Route.AddPerson)
            }

            ContextMenuOption.CHANGE_CURRENCY -> {
                _state.value = _state.value.copy(isPresentingCurrencies = true)
            }

            ContextMenuOption.SETTINGS -> {
                // TODO
            }
        }
    }

    private fun handleDismissActions() {
        _state.value = _state.value.copy(
            isPresentingEditPerson = false,
            isPresentingPersonDeleted = false,
            isPresentingAddOptions = false,
            isPresentingCurrencies = false,
            isPresentingContextMenu = false
        )
    }

    private fun showEditPersonDialog(person: Person) {
        editPerson = person
        _state.value = _state.value.copy(
            isPresentingEditPerson = true
        )
    }

    private fun observePersons() {
        personsRepository.getAllPersonsAsFlow()
            .onEach { persons ->
                for (person in persons) {
                    AppLogger.testHej("Person: $person")
                }

                val currentUser = persons.find { it.isCurrentUser }
                val users = persons.filter { !it.isCurrentUser }

                _state.emit(
                    _state.value.copy(
                        users = users,
                        currentUser = currentUser
                    )
                )
            }
            .launchIn(viewModelScope)
    }

    private fun refreshCurrencies() {
        viewModelScope.launch {
            currencyRepository.getLatestExchangeRates()
        }
    }
}
