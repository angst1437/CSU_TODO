package com.example.csu_todo.presenter

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.csu_todo.R
import com.example.csu_todo.databinding.FragmentCreateTaskBinding
import com.example.csu_todo.di.appComponent
import com.example.csu_todo.domain.AddTaskUseCase
import com.example.csu_todo.domain.GetTaskByIdUseCase
import com.example.csu_todo.domain.UpdateTaskUseCase
import dev.androidbroadcast.vbpd.viewBinding
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateTaskFragment : Fragment(R.layout.fragment_create_task) {

    private val binding by viewBinding(FragmentCreateTaskBinding::bind)

    @Inject
    lateinit var addTaskUseCase: AddTaskUseCase

    @Inject
    lateinit var updateTaskUseCase: UpdateTaskUseCase

    @Inject
    lateinit var getTaskByIdUseCase: GetTaskByIdUseCase

    private var taskId: Int = -1

    override fun onAttach(context: Context) {
        context.appComponent.inject(this)
        super.onAttach(context)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        taskId = arguments?.getInt("taskId", -1) ?: -1

        if (taskId != -1) {
            loadTaskForEdit(taskId)
        }

        binding.btnSave.setOnClickListener {
            saveTask()
        }
    }

    private fun loadTaskForEdit(id: Int) {
        viewLifecycleOwner.lifecycleScope.launch {
            val task = getTaskByIdUseCase(id)
            if (task != null) {
                binding.etTitle.setText(task.title)
                binding.etDescription.setText(task.description)
                binding.tvTitle.text = "Редактировать задачу"
            } else {
                Toast.makeText(context, "Задача не найдена", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }
    }

    private fun saveTask() {
        val title = binding.etTitle.text?.toString()?.trim()
        val description = binding.etDescription.text?.toString()?.trim()

        if (title.isNullOrEmpty()) {
            binding.tilTitle.error = "Введите название"
            return
        } else {
            binding.tilTitle.error = null
        }

        viewLifecycleOwner.lifecycleScope.launch {
            val task = if (taskId != -1) {
                getTaskByIdUseCase(taskId)?.copy(
                    title = title,
                    description = description ?: ""
                ) ?: run {
                    Toast.makeText(context, "Не удалось загрузить задачу", Toast.LENGTH_SHORT).show()
                    return@launch
                }
            } else {
                com.example.csu_todo.data.db.TaskEntity(
                    id = 0,
                    title = title,
                    description = description ?: "",
                    status = "TODO"
                )
            }

            if (taskId != -1) {
                updateTaskUseCase(task)
                Toast.makeText(context, "Задача обновлена", Toast.LENGTH_SHORT).show()
            } else {
                addTaskUseCase(task)
                Toast.makeText(context, "Задача создана", Toast.LENGTH_SHORT).show()
            }
            findNavController().navigateUp()
        }
    }
}