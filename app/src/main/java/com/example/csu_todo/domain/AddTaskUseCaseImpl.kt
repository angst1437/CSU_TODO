package com.example.csu_todo.domain

import com.example.csu_todo.data.repository.AppRepository
import com.example.csu_todo.data.db.TaskEntity
import javax.inject.Inject

class AddTaskUseCaseImpl @Inject constructor(
    private val repository: AppRepository
) : AddTaskUseCase {
    override suspend fun invoke(task: TaskEntity) = repository.addTask(task)
}