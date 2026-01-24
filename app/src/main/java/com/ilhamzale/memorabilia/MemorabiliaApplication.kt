package com.ilhamzale.memorabilia

import android.app.Application
import com.ilhamzale.memorabilia.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class MemorabiliaApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@MemorabiliaApplication)
            modules(appModules)
        }
    }
}