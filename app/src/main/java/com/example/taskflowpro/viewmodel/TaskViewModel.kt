package com.example.taskflowpro.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.taskflowpro.data.Task
import com.example.taskflowpro.data.TaskDatabase
import com.example.taskflowpro.data.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TaskRepository(TaskDatabase.getDatabase(application).taskDao())

    val allTasks: LiveData<List<Task>> = repository.allTasks
    val completedTasks: LiveData<List<Task>> = repository.completedTasks
    val pendingTasks: LiveData<List<Task>> = repository.pendingTasks

    fun addTask(task: Task) {
        viewModelScope.launch { repository.insert(task) }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.update(task) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.delete(task) }
    }

    fun toggleComplete(task: Task) {
        updateTask(task.copy(isCompleted = !task.isCompleted))
    }

    fun getTaskById(id: Int): LiveData<Task?> = repository.getById(id)
}
