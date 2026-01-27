package com.oladahl.splitta.domain.util

import kotlin.random.Random
import kotlin.time.Clock

object IdGenerator {
    fun newId(): String {
        val time = Clock.System.now().toEpochMilliseconds()
        val random = Random.nextInt(1_000_000)
        return "$time-$random"
    }
}