package com.oladahl.splitta.domain.use_case

import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository

class UpdatePersonUseCase(
    private val personsRepository: PersonsRepository
) {

    fun execute(person: Person) {
        if (person.id.isEmpty()) {
            throw Exception("Person id cannot be empty")
        }

        personsRepository.updatePerson(person)
    }
}