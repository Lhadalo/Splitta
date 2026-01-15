package com.oladahl.splitta

import com.oladahl.splitta.domain.NetworkResult
import com.oladahl.splitta.domain.model.Currency

class TestClass(val name: String, val age: Int)

object TestObject {
    fun getTest(): List<TestClass> {
        return listOf(
            TestClass("Test", 1),
            TestClass("Test2", 2)
        )
    }
}

class TestRepository {

    fun getData(): NetworkResult<List<Currency>> {
        return NetworkResult.Success(emptyList())
    }
}