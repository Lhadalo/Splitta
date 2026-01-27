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
import com.oladahl.splitta.screens.overview.component.AddOption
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
                _state.value = _state.value.copy(
                    isPresentingAddOptions = true
                )
            }

            is OverviewScreenAction.OnPersonClick -> {
                AppLogger.testHej("Person clicked: ${action.person}")
            }

            is OverviewScreenAction.OnPersonLongClick -> {
                editPerson = action.person
                _state.value = _state.value.copy(
                    isPresentingEditPerson = true
                )
            }

            OverviewScreenAction.OnDismissRequest -> {
                _state.value = _state.value.copy(
                    isPresentingEditPerson = false,
                    isPresentingPersonDeleted = false,
                    isPresentingAddOptions = false,
                    isPresentingCurrencies = false,
                    isPresentingContextMenu = false
                )
            }

            is OverviewScreenAction.OnPersonDelete -> {
                _state.value = _state.value.copy(
                    isPresentingEditPerson = false,
                    isPresentingPersonDeleted = true
                )

                val personToDelete = editPerson ?: return
                personsRepository.deletePerson(personToDelete)

                viewModelScope.launch {
                    val result = state.value.snackbarHostState.showSnackbar(
                        message = "${personToDelete.fullName} deleted.",
                        actionLabel = "Undo",
                        duration = SnackbarDuration.Long
                    )
                    when (result) {
                        SnackbarResult.ActionPerformed -> {
                            // Restore person to database
                            personsRepository.addPerson(personToDelete)
                            AppLogger.testHej("Action Performed")
                        }

                        SnackbarResult.Dismissed -> {
                            /* Handle snackbar dismissed */
                            AppLogger.testHej("Dismissed")
                        }
                    }

                    AppLogger.testHej("Person gone")
                    // Clear state
                    editPerson = null
                }
            }

            is OverviewScreenAction.OnPersonEdit -> {
                val personToEdit = editPerson ?: return
                navigator.navigateTo(EditPerson(personToEdit.id))
                _state.value = _state.value.copy(isPresentingEditPerson = false)
            }

            is OverviewScreenAction.OnAddOptionClick -> {
                when (action.option) {
                    AddOption.NEW_EXPENSE -> {}
                    AddOption.NEW_PAYMENT -> {}
                }
            }

            OverviewScreenAction.OnChangeCurrency -> {
                _state.value = _state.value.copy(isPresentingCurrencies = true)
            }

            OverviewScreenAction.OnContextMenuClick -> {
                _state.value = _state.value.copy(isPresentingContextMenu = true)
            }

            is OverviewScreenAction.OnContextMenuOptionClick -> {
                _state.value = _state.value.copy(isPresentingContextMenu = false)
                when (action.option) {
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
        }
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
