package com.oladahl.splitta.domain.cache

import com.oladahl.splitta.domain.model.Person
import kotlinx.coroutines.flow.Flow

interface PersonCache {
    fun addPerson(person: Person): String
    fun updatePerson(person: Person)
    fun getAllPersonsAsFlow(): Flow<List<Person>>
    fun getAllPersons(): List<Person>
    fun getPerson(id: String): Person?
    fun deleteAllPersons()
    fun deletePerson(id: String)
}