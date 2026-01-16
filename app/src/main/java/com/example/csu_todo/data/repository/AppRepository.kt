package com.example.csu_todo.data.repository

import com.example.csu_todo.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow

interface AppRepository {
    fun getTasks(): Flow<List<TaskEntity>>
    suspend fun addTask(taskEntity: TaskEntity)
    suspend fun updateTask(taskEntity: TaskEntity)
    suspend fun deleteTask(taskEntity: TaskEntity)

    suspend fun getTaskById(id: Int): TaskEntity?
}