package com.example.taskflowpro.data

import androidx.lifecycle.LiveData

class TaskRepository(private val dao: TaskDao) {
    val allTasks: LiveData<List<Task>> = dao.getAllTasks()
    val completedTasks: LiveData<List<Task>> = dao.getCompletedTasks()
    val pendingTasks: LiveData<List<Task>> = dao.getPendingTasks()

    fun getById(id: Int): LiveData<Task?> = dao.getTaskById(id)
    suspend fun insert(task: Task) = dao.insert(task)
    suspend fun update(task: Task) = dao.update(task)
    suspend fun delete(task: Task) = dao.delete(task)
}
