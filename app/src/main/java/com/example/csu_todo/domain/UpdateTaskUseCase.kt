package com.example.csu_todo.domain

import com.example.csu_todo.data.db.TaskEntity

interface UpdateTaskUseCase {
    suspend operator fun invoke(task: TaskEntity)
}