package com.ilhamzale.memorabilia.di

import com.cloudinary.android.MediaManager
import com.ilhamzale.memorabilia.BuildConfig
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val cloudinaryModule = module {
    single {
        try {
            val config = mapOf(
                "cloud_name" to BuildConfig.CLOUD_NAME,
                "api_key" to BuildConfig.API_KEY,
                "secure" to true
            )
            MediaManager.init(androidContext(), config)
            MediaManager.get()
        } catch (e: IllegalStateException) {
            // Already initialized
            MediaManager.get()
        }
    }
}
