package com.oladahl.splitta.data.local.db

import app.cash.sqldelight.Query
import com.oladahl.splitta.domain.cache.PersonCache
import com.oladahl.splitta.domain.model.Person
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

// TODO: Är inte en cache egentligen
class PersonCacheImpl(
    databaseDriverFactory: DatabaseDriverFactory
) : PersonCache {
    private val database = PersonDatabase(databaseDriverFactory.createDriver())
    private val dbQueries = database.personDatabaseQueries

    override fun addPerson(person: Person) {
        dbQueries.inserOrReplacePerson(
            firstName = person.firstName,
            lastName = person.lastName,
            balance = person.balance
        )
    }

    override fun getAllPersonsFlow(): Flow<List<Person>> = callbackFlow {
        val listener = Query.Listener {
            try {
                val persons = dbQueries.getAllPersons()
                    .executeAsList()
                    .map {
                        Person(
                            id = it.id,
                            firstName = it.firstName,
                            lastName = it.lastName,
                            balance = it.balance
                        )
                    }
                trySend(persons)
            } catch (e: Exception) {
                trySend(emptyList())
            }
        }

        val query = dbQueries.getAllPersons()
        query.addListener(listener)
        listener.queryResultsChanged() // emit initial data

        awaitClose {
            query.removeListener(listener)
        }
    }

    override fun getAllPersons(): List<Person> {
        val persons = dbQueries.getAllPersons().executeAsList()
        return persons.map {
            Person(
                id = it.id,
                firstName = it.firstName,
                lastName = it.lastName,
                balance = it.balance
            )
        }
    }

    override fun deleteAllPersons() {
        dbQueries.deleteAllPersons()
    }

    override fun deletePerson(id: Long) {
        dbQueries.deletePerson(id)
    }
}