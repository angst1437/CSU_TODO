package com.example.csu_todo.domain

import com.example.csu_todo.data.repository.AppRepository
import com.example.csu_todo.data.db.TaskEntity
import javax.inject.Inject

class DeleteTaskUseCaseImpl @Inject constructor(
        private val repository: AppRepository
) : DeleteTaskUseCase {
    override suspend fun invoke(task: TaskEntity) = repository.deleteTask(task)
}