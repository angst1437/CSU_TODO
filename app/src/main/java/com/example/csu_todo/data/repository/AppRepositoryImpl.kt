package com.example.csu_todo.data.repository

import com.example.csu_todo.data.db.TaskDao
import com.example.csu_todo.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
): AppRepository {
    override fun getTasks(): Flow<List<TaskEntity>> = taskDao.getTasks()
    override suspend fun addTask(taskEntity: TaskEntity) = taskDao.insertTask(taskEntity)
    override suspend fun deleteTask(taskEntity: TaskEntity) = taskDao.deleteTask(taskEntity)
    override suspend fun updateTask(taskEntity: TaskEntity) = taskDao.updateTask(taskEntity)
    override suspend fun getTaskById(id: Int): TaskEntity? = taskDao.getTaskById(id)
}