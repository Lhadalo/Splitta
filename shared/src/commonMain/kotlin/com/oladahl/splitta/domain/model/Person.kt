package com.oladahl.splitta.domain.model

data class Person(
    val id: String = "",
    val firstName: String,
    val lastName: String,
    val balance: Double,
    val isCurrentUser: Boolean = false
) {
    val fullName: String
        get() = "$firstName $lastName"

    companion object {
        fun forPreview() = Person(
            id = "1",
            firstName = "Molgan",
            lastName = "Johansson",
            balance = 123.0,
            isCurrentUser = true
        )

        fun forPreviews(): List<Person> = listOf(
            Person(id = "1", firstName = "Karl-Johan", lastName = "Klang", balance = 0.0),
            Person(id = "2", firstName =  "Måns", lastName = "Lindén", balance = 0.0),
            Person(id = "3", firstName =  "Ola", lastName = "Dahl", balance = 0.0),
        )
    }
}