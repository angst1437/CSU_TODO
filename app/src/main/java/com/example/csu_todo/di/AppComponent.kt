package com.example.csu_todo.di

import com.example.csu_todo.presenter.CreateTaskFragment
import com.example.csu_todo.presenter.MainFragment
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {
    fun inject(fragment: MainFragment)
    fun inject(fragment: CreateTaskFragment)
}