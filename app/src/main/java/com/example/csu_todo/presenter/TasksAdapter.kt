package com.example.csu_todo.presenter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.csu_todo.data.db.TaskEntity
import com.example.csu_todo.databinding.ItemTaskBinding

class TasksAdapter(
    private val onTaskClick: (TaskEntity) -> Unit,
    private val onStatusClick: (TaskEntity) -> Unit,
    private val onDeleteClick: (TaskEntity) -> Unit
) : ListAdapter<TaskEntity, TasksAdapter.TaskViewHolder>(TaskDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemTaskBinding.inflate(inflater, parent, false)
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(task: TaskEntity) {
            binding.tvTitle.text = task.title
            binding.tvDescription.text = task.description
            binding.tvStatusLabel.text = task.status

            binding.tvStatusLabel.setTextColor(
                when (task.status) {
                    "TODO" -> 0xFFFF9800.toInt()
                    "IN PROGRESS" -> 0xFFBA68C8.toInt()
                    "DONE" -> 0xFF4CAF50.toInt()
                    else -> 0xFF9E9E9E.toInt()
                }
            )

            binding.root.setOnClickListener { onTaskClick(task) }
            binding.tvStatusLabel.setOnClickListener { onStatusClick(task) }
            binding.btnDelete.setOnClickListener { onDeleteClick(task) }
        }
    }

    companion object {
        val TaskDiffCallback = object : DiffUtil.ItemCallback<TaskEntity>() {
            override fun areItemsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: TaskEntity, newItem: TaskEntity): Boolean =
                oldItem == newItem
        }
    }
}