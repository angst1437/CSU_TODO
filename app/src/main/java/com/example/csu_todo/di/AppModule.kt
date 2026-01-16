package com.example.csu_todo.di

import android.content.Context
import androidx.room.Room
import com.example.csu_todo.data.db.AppDB
import com.example.csu_todo.data.db.TaskDao
import dagger.Module
import dagger.Provides
import javax.inject.Singleton


@Module(
    includes = [
        ViewModelModule::class,
        AppBindsModule::class
    ]
)
class AppModule(private val context: Context) {
    @Provides
    @Singleton
    fun provideDatabase(): AppDB {
        return Room.databaseBuilder(context, AppDB::class.java, "todo_db").build()
    }

    @Provides
    @Singleton
    fun provideDao(db: AppDB): TaskDao = db.taskDao()
}