package com.oladahl.splitta

import android.app.Application
import com.oladahl.splitta.di.androidModule
import com.oladahl.splitta.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class SplittaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        startKoin {
            androidContext(this@SplittaApplication)
            androidLogger()
            modules(appModule() + androidModule)
        }
    }
}