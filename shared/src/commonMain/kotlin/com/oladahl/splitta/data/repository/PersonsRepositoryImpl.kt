package com.oladahl.splitta.data.repository

import com.oladahl.splitta.domain.cache.PersonCache
import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository
import kotlinx.coroutines.flow.Flow

class PersonsRepositoryImpl(
    private val personCache: PersonCache
) : PersonsRepository {
    override fun addPerson(person: Person) {
        personCache.addPerson(person)
    }

    override fun updatePerson(person: Person) {
        personCache.updatePerson(person)
    }

    override fun getAllPersonsAsFlow(): Flow<List<Person>> {
        return personCache.getAllPersonsFlow()
    }

    override fun getAllPersons(): List<Person> {
        return personCache.getAllPersons()
    }

    override fun getPerson(id: String): Person? {
        return personCache.getPerson(id)
    }

    override fun deletePerson(person: Person) {
        personCache.deletePerson(person.id)
    }

    override fun clear() {
        personCache.deleteAllPersons()
    }
}