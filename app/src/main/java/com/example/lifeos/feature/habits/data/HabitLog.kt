package com.example.lifeos.feature.habits.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

// Tracks each day's actual progress0.
@Entity(tableName = "habit_logs")
data class HabitLog (
    @PrimaryKey(autoGenerate = true)
    val id: Int =0,
    val habitId: Int,
    val date: LocalDate,
    val progress: Int   // for BOOLEAN: 0 or 1. For COUNT: actual count so far that day
)