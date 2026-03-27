package com.example.tcgdex

import android.app.Application
import com.example.tcgdex.di.dataModule
import com.example.tcgdex.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class TCGDexApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@TCGDexApplication)
            modules(networkModule, dataModule)
        }
    }
}
