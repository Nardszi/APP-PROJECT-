package com.example.taskflowpro.ui.tasklist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskflowpro.databinding.FragmentTaskListBinding
import com.example.taskflowpro.ui.home.HomeFragmentDirections
import com.example.taskflowpro.viewmodel.TaskViewModel

enum class TaskFilter { ALL, COMPLETED, PENDING }

class TaskListFragment : Fragment() {

    companion object {
        private const val ARG_FILTER = "filter"
        fun newInstance(filter: TaskFilter): TaskListFragment {
            return TaskListFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_FILTER, filter.name)
                }
            }
        }
    }

    private var _binding: FragmentTaskListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTaskListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val filter = TaskFilter.valueOf(arguments?.getString(ARG_FILTER) ?: TaskFilter.ALL.name)
        val adapter = TaskAdapter(
            onTaskClick = { task ->
                findNavController().navigate(HomeFragmentDirections.actionHomeToDetail(task.id))
            },
            onToggleComplete = { task -> viewModel.toggleComplete(task) }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
        val liveData = when (filter) {
            TaskFilter.ALL -> viewModel.allTasks
            TaskFilter.COMPLETED -> viewModel.completedTasks
            TaskFilter.PENDING -> viewModel.pendingTasks
        }
        liveData.observe(viewLifecycleOwner) { tasks ->
            adapter.submitList(tasks)
            binding.emptyView.visibility = if (tasks.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
