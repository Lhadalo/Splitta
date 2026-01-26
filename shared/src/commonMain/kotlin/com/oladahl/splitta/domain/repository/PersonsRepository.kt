package com.oladahl.splitta.domain.repository

import com.oladahl.splitta.domain.model.Person
import kotlinx.coroutines.flow.Flow

interface PersonsRepository {
    fun addPerson(person: Person)

    fun updatePerson(person: Person)

    fun getAllPersonsAsFlow(): Flow<List<Person>>

    fun getAllPersons(): List<Person>

    fun getPerson(id: String): Person?

    fun deletePerson(person: Person)

    fun clear()
}