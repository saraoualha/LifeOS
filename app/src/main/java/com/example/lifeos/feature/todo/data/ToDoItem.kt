package com.example.lifeos.feature.todo.data

data class ToDoItem(
    val id: Int,
    val title: String,
    val dueDate: String?,
    var isDone: Boolean
)