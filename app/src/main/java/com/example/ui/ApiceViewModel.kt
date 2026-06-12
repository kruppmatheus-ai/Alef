package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ApiceApplication
import com.example.model.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ApiceViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as ApiceApplication).taskRepository

    val tasks: StateFlow<List<Task>> = repository.allTasks
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addTask(type: String, subject: String, targetName: String, targetPhone: String, amount: Double? = null) {
        viewModelScope.launch {
            repository.insertTask(
                Task(
                    type = type,
                    subject = subject,
                    targetName = targetName,
                    targetPhone = targetPhone,
                    amount = amount,
                    status = "PENDING"
                )
            )
        }
    }

    fun completeTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task.copy(status = "SUCCESS"))
        }
    }
}
