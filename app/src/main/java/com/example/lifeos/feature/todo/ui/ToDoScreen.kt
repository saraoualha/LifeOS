package com.example.lifeos.feature.todo.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lifeos.feature.todo.data.ToDoItem


@Composable
fun ToDoScreen(modifier: Modifier = Modifier) {
    val sampleTodos = listOf(
        ToDoItem(1, "Buy groceries", "2026-07-06", false),
        ToDoItem(2, "Finish Kotlin exercise", null, false),
        ToDoItem(3, "Call mom", "2026-07-05", true)
    )

    LazyColumn(modifier = modifier) {
        items(sampleTodos) { todo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            )
            { Text(text = "${todo.title} — ${todo.dueDate ?: "No due date"}") }
        }
    }
}