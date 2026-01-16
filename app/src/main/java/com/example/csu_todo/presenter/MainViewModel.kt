package com.example.csu_todo.presenter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.csu_todo.data.db.TaskEntity
import com.example.csu_todo.domain.DeleteTaskUseCase
import com.example.csu_todo.domain.GetTasksUseCase
import com.example.csu_todo.domain.UpdateTaskUseCase
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject
import kotlinx.coroutines.launch

class MainViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val _tasks = MutableLiveData<List<TaskEntity>>()
    val tasks: LiveData<List<TaskEntity>> = _tasks

    init {
        viewModelScope.launch(Dispatchers.IO) {
            getTasksUseCase().collect { list ->
                _tasks.postValue(list)
            }
        }
    }

    fun updateStatus(task: TaskEntity, newStatus: String) {
        viewModelScope.launch(Dispatchers.IO) {
            updateTaskUseCase(task.copy(status = newStatus))
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            deleteTaskUseCase(task)
        }
    }
}