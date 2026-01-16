package com.example.csu_todo.domain

import com.example.csu_todo.data.db.TaskEntity
import com.example.csu_todo.data.repository.AppRepository
import javax.inject.Inject

class GetTaskByIdUseCaseImpl @Inject constructor(
    private val repository: AppRepository
) : GetTaskByIdUseCase {
    override suspend fun invoke(id: Int): TaskEntity? = repository.getTaskById(id)
}