package com.oladahl.splitta.domain.use_case

import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository
import com.oladahl.splitta.domain.util.PersonAlreadyExistsException

class AddPersonUseCase(
    private val personsRepository: PersonsRepository
) {
    fun execute(person: Person) {
        val allPersons = personsRepository.getAllPersons()
        val existingPerson = allPersons.find { it.firstName == person.firstName && it.lastName == person.lastName }

        if (existingPerson != null) {
            // Handle the case where a person with the same first and last name already exists
            throw PersonAlreadyExistsException("Both first name and last name already exist")
        }

        personsRepository.addPerson(person)
    }
}
