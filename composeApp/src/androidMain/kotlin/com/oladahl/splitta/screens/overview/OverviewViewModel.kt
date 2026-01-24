package com.oladahl.splitta.screens.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository
import com.oladahl.splitta.navigation.Route
import com.oladahl.splitta.navigation.navigator.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

data class OverviewState(
    val profile: Person? = null,
    val persons: List<Person> = emptyList()
)

class OverviewViewModel(
    private val personsRepository: PersonsRepository,
    private val navigator: Navigator<Route>
) : ViewModel() {
    private val _state = MutableStateFlow(
        OverviewState(
            profile = Person(
                firstName = "Ola",
                lastName = "Dahl",
                balance = 0.0
            )
        )
    )
    val state = _state
        .onStart {
            updatePersons()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            OverviewState()
        )

    fun handleOnFabClick() {
        navigator.navigateTo(Route.AddPerson)
    }

    private fun updatePersons() {
        personsRepository.getAllPersonsAsFlow()
            .onEach { persons ->
                _state.emit(_state.value.copy(persons = persons))
            }
            .launchIn(viewModelScope)
    }
}