package com.example.taskflowpro.ui.taskdetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.taskflowpro.databinding.FragmentTaskDetailBinding
import com.example.taskflowpro.viewmodel.TaskViewModel

class TaskDetailFragment : Fragment() {

    private var _binding: FragmentTaskDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private val args: TaskDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTaskDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getTaskById(args.taskId).observe(viewLifecycleOwner) { task ->
            if (task == null) {
                findNavController().popBackStack()
                return@observe
            }
            binding.tvTitle.text = task.title
            binding.tvDescription.text = task.description
            binding.tvStatus.text = if (task.isCompleted) "Completed" else "Pending"
            binding.btnEdit.setOnClickListener {
                findNavController().navigate(
                    TaskDetailFragmentDirections.actionDetailToAddedit(task.id)
                )
            }
            binding.btnDelete.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Task")
                    .setMessage("Are you sure you want to delete this task?")
                    .setPositiveButton("Confirm") { _, _ ->
                        viewModel.deleteTask(task)
                        findNavController().popBackStack()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
