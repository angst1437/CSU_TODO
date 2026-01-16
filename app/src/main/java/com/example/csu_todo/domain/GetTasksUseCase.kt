package com.example.csu_todo.domain


import com.example.csu_todo.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow

interface GetTasksUseCase {
    operator fun invoke() : Flow<List<TaskEntity>>
}