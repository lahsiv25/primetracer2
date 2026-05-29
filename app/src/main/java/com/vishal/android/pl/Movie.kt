package com.vishal.android.pl

import android.app.Application
import com.vishal.android.pl.di.module
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class Movie(): Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin{
            androidLogger()
            androidContext(this@Movie)
            modules(module)
        }
    }

}