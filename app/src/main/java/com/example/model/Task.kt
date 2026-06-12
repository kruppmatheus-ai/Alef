package com.example.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "tasks")
@Serializable
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String, // "COBRANCA", "CONVITE", "INTERACAO"
    val subject: String,
    val targetName: String,
    val targetPhone: String,
    val amount: Double? = null,
    val status: String = "PENDING", // "PENDING", "SUCCESS", "FAILED"
    val timestamp: Long = System.currentTimeMillis()
)
