package com.example.lifeos.core.database

import androidx.room.TypeConverter
import java.time.LocalDate

class Converters {

    // Room can't store LocalDate into SQLite.
    @TypeConverter
    fun fromEpochDay(value: Long?): LocalDate? {
        return value?.let { LocalDate.ofEpochDay(it) }
    }

    @TypeConverter
    fun toEpochDay(date: LocalDate?): Long? {
        return date?.toEpochDay()
    }
}