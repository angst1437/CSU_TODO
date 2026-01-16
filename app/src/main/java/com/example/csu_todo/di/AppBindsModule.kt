package com.example.csu_todo.di

import com.example.csu_todo.data.repository.AppRepository
import com.example.csu_todo.data.repository.AppRepositoryImpl
import com.example.csu_todo.domain.AddTaskUseCase
import com.example.csu_todo.domain.AddTaskUseCaseImpl
import com.example.csu_todo.domain.DeleteTaskUseCase
import com.example.csu_todo.domain.DeleteTaskUseCaseImpl
import com.example.csu_todo.domain.GetTaskByIdUseCase
import com.example.csu_todo.domain.GetTaskByIdUseCaseImpl
import com.example.csu_todo.domain.GetTasksUseCase
import com.example.csu_todo.domain.GetTasksUseCaseImpl
import com.example.csu_todo.domain.UpdateTaskUseCase
import com.example.csu_todo.domain.UpdateTaskUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
interface AppBindsModule {
    @Binds
    fun bindAppRepository(appRepository: AppRepositoryImpl): AppRepository

    @Binds
    fun bindAddTaskUseCase(useCase: AddTaskUseCaseImpl): AddTaskUseCase

    @Binds
    fun bindDeleteTaskUseCase(useCase: DeleteTaskUseCaseImpl): DeleteTaskUseCase

    @Binds
    fun bindGetTasksUseCase(useCase: GetTasksUseCaseImpl): GetTasksUseCase

    @Binds
    fun bindUpdateTaskUseCase(useCase: UpdateTaskUseCaseImpl): UpdateTaskUseCase

    @Binds
    fun bindGetTaskByIdUseCase(useCase: GetTaskByIdUseCaseImpl): GetTaskByIdUseCase
}