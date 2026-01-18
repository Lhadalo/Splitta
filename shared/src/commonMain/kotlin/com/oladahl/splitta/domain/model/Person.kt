package com.oladahl.splitta.domain.model

data class Person(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val balance: Double
) {
    companion object {
        fun forPreviews(): List<Person> = listOf(
            Person(id = 1, firstName = "Karl-Johan", lastName = "Klang", balance = 0.0),
            Person(id = 2, firstName =  "Måns", lastName = "Lindén", balance = 0.0),
            Person(id = 3, firstName =  "Ola", lastName = "Dahl", balance = 0.0),
        )
    }
}