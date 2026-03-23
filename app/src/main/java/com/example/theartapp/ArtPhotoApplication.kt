package com.example.theartapp

import android.app.Application
import com.example.theartapp.data.AppContainer
import com.example.theartapp.data.DefaultAppContainer

class ArtPhotoApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
