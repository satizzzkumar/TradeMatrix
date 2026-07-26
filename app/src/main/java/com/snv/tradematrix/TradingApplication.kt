package com.snv.tradematrix

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TradingApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}