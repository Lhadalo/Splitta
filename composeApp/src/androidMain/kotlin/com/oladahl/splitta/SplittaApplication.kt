package com.oladahl.splitta

import android.app.Application
import com.oladahl.splitta.di.androidModules
import com.oladahl.splitta.di.appModules
import com.oladahl.splitta.di.platformModule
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
            modules(appModules() + androidModules() + platformModule())
        }
    }
}