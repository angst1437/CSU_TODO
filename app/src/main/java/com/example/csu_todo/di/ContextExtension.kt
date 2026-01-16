package com.example.csu_todo.di

import android.content.Context
import com.example.csu_todo.MyApplication

val Context.appComponent: AppComponent
    get() = (applicationContext as? MyApplication)
        ?.appComponent
        ?: throw IllegalStateException(
            "Context.applicationContext is not MyApplication"
        )