package com.example.weatherapp

import android.app.Application
import com.example.weatherapp.core.di.appModule
import com.example.weatherapp.core.di.calculatorModule
import com.example.weatherapp.core.di.weatherModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                appModule,
                weatherModule,
                calculatorModule
            )
        }
    }
}