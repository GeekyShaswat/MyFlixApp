package com.myflix.app

import android.app.Application
import com.myflix.app.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyFlixApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyFlixApplication)
            modules(appModule)
        }
    }
}
