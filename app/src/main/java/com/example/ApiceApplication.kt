package com.example

import android.app.Application
import androidx.room.Room
import com.example.data.AppDatabase
import com.example.data.TaskRepository

class ApiceApplication : Application() {
    lateinit var database: AppDatabase
    lateinit var taskRepository: TaskRepository

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(this, AppDatabase::class.java, "apice-db").build()
        taskRepository = TaskRepository(database.taskDao())
    }
}
