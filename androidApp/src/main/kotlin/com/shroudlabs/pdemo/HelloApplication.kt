package com.shroudlabs.pdemo

import android.app.Application
import com.shroudlabs.pdemo.di.initKoin

class HelloApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}
