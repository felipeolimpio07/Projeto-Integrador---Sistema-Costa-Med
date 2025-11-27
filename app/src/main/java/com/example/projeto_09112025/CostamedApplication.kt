package com.example.projeto_09112025

import android.app.Application

class CostamedApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
