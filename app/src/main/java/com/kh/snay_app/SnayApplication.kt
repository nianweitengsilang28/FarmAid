package com.kh.snay_app

import android.app.Application
import com.kh.snay_app.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class SnayApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this
        initKoin()
    }

    private fun initKoin() {
        startKoin {
            androidContext(this@SnayApplication)
            modules(appModule)
        }
    }

    companion object {
        lateinit var instance: SnayApplication
            private set
    }
}
