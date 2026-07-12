package com.example.lifeos.feature.habits.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lifeos.feature.habits.data.Habit
import com.example.lifeos.feature.habits.data.HabitDao
import com.example.lifeos.feature.habits.data.HabitLog
import com.example.lifeos.feature.habits.data.HabitType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.LocalDate

class HabitViewModel(private val dao: HabitDao) : ViewModel() {
    val habits: Flow<List<Habit>> = dao.getAllHabits()

    fun addHabit(name: String, type: HabitType, targetCount: Int?) {
        viewModelScope.launch {
            dao.insertHabit(Habit(name = name, type = type, targetCount = targetCount))
        }
    }

    fun deleteHabit(habit: Habit) {
        viewModelScope.launch {
            dao.deleteHabit(habit)
        }
    }

    fun getLogsForHabit(habitId: Int): Flow<List<HabitLog>> {
        return dao.getLogsForHabit(habitId)
    }

    // Checks if today already has a log for this habit.
    fun logProcess(habit: Habit, progress: Int) {
        viewModelScope.launch {
            val today = LocalDate.now()
            val existingLog = dao.getLogForDate(habit.id, today)

            if (existingLog != null) {
                dao.upsertLog(existingLog.copy(progress = progress))
            } else {
                dao.upsertLog(HabitLog(habitId = habit.id, date = today, progress = progress))
            }
        }
    }

    fun calculateStreak(logs: List<HabitLog>, targetCount: Int?): Int {

        val requiredProgress = targetCount ?: 1
        // Turn the raw logs into just a set of dates where the habit was actually completed.
        val completedDates = logs.filter { it.progress >= requiredProgress }.map { it.date }.toSet()

        var streak = 0
        var dateToCheck = LocalDate.now()

        // Walk backward one day at a time, starting from today.
        // Keep counting as long as each day we check was completed.
        // The moment we hit a day NOT in completedDates, the streak is broken and the loop stops.
        while (completedDates.contains(dateToCheck)){
            streak++
            dateToCheck = dateToCheck.minusDays(1)
        }

        return streak
    }
}

class HabitViewModelFactory(private val dao : HabitDao) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return HabitViewModel(dao) as T
    }
}