package com.oladahl.splitta.data.repository

import com.oladahl.splitta.data.local.preferences.AppPreferences
import com.oladahl.splitta.domain.cache.PersonCache
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class PersonsRepositoryImpl(
    private val personCache: PersonCache,
    private val preferences: AppPreferences
) : PersonsRepository {
    override fun addPerson(person: Person) {
        val newId = personCache.addPerson(person)

        if (person.isCurrentUser) {
            preferences.saveCurrentPersonId(newId)
        }
    }

    override fun updatePerson(person: Person) {
        personCache.updatePerson(person)

        if (person.isCurrentUser) {
            preferences.saveCurrentPersonId(person.id)
        }
    }

    override fun getAllPersonsAsFlow(): Flow<List<Person>> {
        return combine(
            personCache.getAllPersonsAsFlow(),
            preferences.getCurrentPersonIdAsFlow()
        ) { persons, currentUserId ->
            persons.map { person ->
                person.copy(isCurrentUser = person.id == currentUserId)
            }
        }
    }

    override fun getPerson(id: String): Person? {
        val currentUserId = preferences.getCurrentPersonId()
        return personCache.getPerson(id)
            ?.copy(isCurrentUser = id == currentUserId)
    }

    override fun deletePerson(person: Person) {
        personCache.deletePerson(person.id)
    }

    override fun clear() {
        personCache.deleteAllPersons()
    }

    override fun saveCurrentPersonId(personId: String) {
        preferences.saveCurrentPersonId(personId)
    }

    override fun getCurrentPersonId(): String {
        return preferences.getCurrentPersonId()
    }
}