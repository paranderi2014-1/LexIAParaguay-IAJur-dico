package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deadlines")
data class DeadlineEntity(
    @PrimaryKey
    val id: String,
    val caseId: String,
    val caseTitle: String,
    val title: String,
    val description: String,
    val dueDateMillis: Long,
    val businessDaysRemaining: Int,
    val isFatal: Boolean,
    val isCompleted: Boolean,
    val reminderHour: Int = 9
)
