package com.example.csu_todo

import android.app.Application
import com.example.csu_todo.di.AppComponent
import com.example.csu_todo.di.AppModule
import com.example.csu_todo.di.DaggerAppComponent

class MyApplication : Application() {
    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder()
            .appModule(AppModule(this))
            .build()
    }
}