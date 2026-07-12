package com.example.lifeos.feature.habits.data

import androidx.room.Entity
import androidx.room.PrimaryKey


enum class HabitType {
    BOOLEAN,    // simple yes/no
    COUNT       // target-based,
}

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val type: HabitType,
    val targetCount: Int? = null   // only used when the habit type == COUNT
)
