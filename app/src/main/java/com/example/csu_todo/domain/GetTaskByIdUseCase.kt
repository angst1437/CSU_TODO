package com.example.csu_todo.domain

import com.example.csu_todo.data.db.TaskEntity

interface GetTaskByIdUseCase {
    suspend operator fun invoke(id: Int): TaskEntity?
}