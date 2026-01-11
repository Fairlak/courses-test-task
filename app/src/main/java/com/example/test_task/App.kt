package com.example.test_task

import android.app.Application
import com.example.core.networkModule
import com.example.home.homeModule
import com.example.login.loginModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(loginModule, networkModule, homeModule)
        }
    }
}
