package com.oladahl.splitta.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.oladahl.splitta.data.local.db.DatabaseDriverFactory
import com.oladahl.splitta.data.local.db.PersonDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<DatabaseDriverFactory> {
        object : DatabaseDriverFactory {
            override fun createDriver(): SqlDriver {
                return NativeSqliteDriver(
                    schema = PersonDatabase.Schema,
                    name = "person_database.db"
                )
            }
        }
    }
}
