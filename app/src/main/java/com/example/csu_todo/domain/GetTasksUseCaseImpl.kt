package com.example.csu_todo.domain

import com.example.csu_todo.data.repository.AppRepository
import com.example.csu_todo.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksUseCaseImpl @Inject constructor(
    private val repository: AppRepository
) : GetTasksUseCase {
    override fun invoke(): Flow<List<TaskEntity>> = repository.getTasks()
}