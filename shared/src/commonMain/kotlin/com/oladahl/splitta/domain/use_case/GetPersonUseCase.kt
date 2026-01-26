package com.oladahl.splitta.domain.use_case

import com.oladahl.splitta.domain.model.Person
import com.oladahl.splitta.domain.repository.PersonsRepository

class GetPersonUseCase(
    private val personsRepository: PersonsRepository
) {
    fun execute(personId: String): Person? {
        return personsRepository.getPerson(personId)
    }
}
