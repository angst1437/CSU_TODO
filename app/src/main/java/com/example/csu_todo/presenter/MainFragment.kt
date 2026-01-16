package com.example.csu_todo.presenter

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.csu_todo.R
import com.example.csu_todo.databinding.FragmentMainBinding
import com.example.csu_todo.di.ViewModelFactory
import com.example.csu_todo.di.appComponent
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class MainFragment : Fragment(R.layout.fragment_main) {

    private val binding by viewBinding(FragmentMainBinding::bind)

    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private val viewModel: MainViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        context.appComponent.inject(this)
        super.onAttach(context)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = TasksAdapter(
            onTaskClick = { task ->
                val action = MainFragmentDirections.actionMainToCreate().setTaskId(task.id)
                findNavController().navigate(action)
            },
            onStatusClick = { task ->
                val newStatus = when (task.status) {
                    "TODO" -> "IN PROGRESS"
                    "IN PROGRESS" -> "DONE"
                    else -> "TODO"
                }
                viewModel.updateStatus(task, newStatus)
            },
            onDeleteClick = { task ->
                viewModel.deleteTask(task)
            }
        )

        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.tasks.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        binding.fabAdd.setOnClickListener {
            val action = MainFragmentDirections.actionMainToCreate()
            findNavController().navigate(action)
        }
    }
}