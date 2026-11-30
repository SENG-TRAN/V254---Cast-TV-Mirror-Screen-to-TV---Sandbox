package com.example.v427_flashlight_sanbox.app

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.google.firebase.Firebase
import com.google.firebase.initialize
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.component.KoinComponent
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class FlashlightApp : Application(), KoinComponent {

    override fun onCreate() {
        super.onCreate()
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        // Koin DI
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@FlashlightApp)
            modules(emptyList())
        }

        // Firebase
        Firebase.initialize(this)
    }
}
