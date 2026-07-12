package com.example.lifeos.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.lifeos.feature.habits.data.Habit
import com.example.lifeos.feature.habits.data.HabitDao
import com.example.lifeos.feature.habits.data.HabitLog
import com.example.lifeos.feature.todo.data.ToDoDao
import com.example.lifeos.feature.todo.data.ToDoItem

@Database(entities = [ToDoItem::class, Habit::class, HabitLog::class], version = 2)
@TypeConverters(Converters::class)
abstract class LifeOSDatabase : RoomDatabase() {

    // How the rest of app the gets access to the DAO.
    abstract fun todoDao(): ToDoDao
    abstract fun habitDao(): HabitDao

    companion object {
        // This annotation makes sure that the changes are immediately visible across threads.
        @Volatile
        private var INSTANCE: LifeOSDatabase? = null

        fun getInstance(context: Context): LifeOSDatabase{

            // Synchronized block prevents two threads from accidentally creating two databases at the exact same time.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LifeOSDatabase::class.java,
                    "lifeos_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}