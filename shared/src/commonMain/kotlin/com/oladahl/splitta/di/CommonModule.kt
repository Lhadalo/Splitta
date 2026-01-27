package com.oladahl.splitta.di

import com.oladahl.splitta.common.Constant.API_KEY
import com.oladahl.splitta.data.local.db.CurrencyCacheImpl
import com.oladahl.splitta.data.local.db.PersonCacheImpl
import com.oladahl.splitta.data.local.preferences.AppPreferences
import com.oladahl.splitta.data.local.preferences.AppPreferencesImpl
import com.oladahl.splitta.data.remote.api.CurrencyApi
import com.oladahl.splitta.data.remote.api.CurrencyApiKtorImpl
import com.oladahl.splitta.data.remote.repository.CurrencyRepositoryImpl
import com.oladahl.splitta.data.repository.PersonsRepositoryImpl
import com.oladahl.splitta.domain.cache.CurrencyCache
import com.oladahl.splitta.domain.cache.PersonCache
import com.oladahl.splitta.domain.repository.CurrencyRepository
import com.oladahl.splitta.domain.repository.PersonsRepository
import com.russhwolf.settings.Settings
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.headers
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.Module
import org.koin.dsl.module

expect fun platformModule(): Module

fun appModules() = listOf(commonModule, useCaseModule)

val commonModule = module {
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 5000
            }
            install(DefaultRequest) {
                headers {
                    append("apiKey", API_KEY)
                }
            }
        }
    }
    single<CurrencyApi> { CurrencyApiKtorImpl(get()) }
    single<PersonCache> { PersonCacheImpl(get()) }
    single<CurrencyCache> { CurrencyCacheImpl(get()) }
    single<CurrencyRepository> { CurrencyRepositoryImpl(get(), get(), get()) }
    single<AppPreferences> { AppPreferencesImpl(Settings()) }
    single<PersonsRepository> { PersonsRepositoryImpl(get(), get()) }
}