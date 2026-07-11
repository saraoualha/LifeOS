package com.example.lifeos.feature.todo.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoDao {
    @Query("SELECT * from todo_items ORDER BY id")
    fun getAllTodos(): Flow<List<ToDoItem>>

    @Insert
    suspend fun insertTodo(todo: ToDoItem)

    @Update
    suspend fun updateTodo(todo: ToDoItem)

    @Delete
    suspend fun deleteTodo(todo: ToDoItem)
}