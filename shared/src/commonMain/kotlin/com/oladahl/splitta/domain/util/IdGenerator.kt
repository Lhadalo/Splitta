package com.oladahl.splitta.domain.util

import ulid.ULID

object IdGenerator {
    fun newId(): String = ULID.randomULID()
}