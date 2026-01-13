package com.oladahl.splitta.domain.model

data class Currency(
    val id: Long = 0L,
    val code: String,
    val rate: Double
) {
    companion object {
        val USD = Currency(code = "USD", rate = 1.0)
        val EUR = Currency(code = "EUR", rate = 0.85)
    }
}
