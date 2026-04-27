package com.example.taskflowpro.ui.addedit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.taskflowpro.data.Task
import com.example.taskflowpro.databinding.FragmentAddEditBinding
import com.example.taskflowpro.viewmodel.TaskViewModel

class AddEditFragment : Fragment() {

    private var _binding: FragmentAddEditBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TaskViewModel by activityViewModels()
    private val args: AddEditFragmentArgs by navArgs()
    private var existingTask: Task? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (args.taskId != -1) {
            viewModel.getTaskById(args.taskId).observe(viewLifecycleOwner) { task ->
                task?.let {
                    existingTask = it
                    binding.etTitle.setText(it.title)
                    binding.etDescription.setText(it.description)
                }
            }
        }
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text?.toString() ?: ""
            if (title.isBlank()) {
                binding.tilTitle.error = "Title cannot be empty"
                return@setOnClickListener
            }
            binding.tilTitle.error = null
            val description = binding.etDescription.text?.toString() ?: ""
            val task = existingTask?.copy(title = title, description = description)
                ?: Task(title = title, description = description)
            if (existingTask != null) {
                viewModel.updateTask(task)
            } else {
                viewModel.addTask(task)
            }
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
