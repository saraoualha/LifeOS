package com.example.lifeos.feature.todo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lifeos.feature.todo.data.ToDoItem

@Preview
@Composable
fun ToDoScreen(modifier: Modifier = Modifier) {
    var sampleTodos by remember {
        mutableStateOf(
            listOf(
                ToDoItem(1, "Buy groceries", "2026-07-06", false),
                ToDoItem(2, "Finish Kotlin exercise", null, false),
                ToDoItem(3, "Call mom", "2026-07-05", true)
            )
        )
    }
    var showAddDialog by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "My Tasks", style = MaterialTheme.typography.titleLarge)
            IconButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Filled.Add, contentDescription = "Add a new task.")
            }
        }

        LazyColumn{
            items(sampleTodos, key = {it.id}) { todo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${todo.title} — ${todo.dueDate ?: "No due date"}",
                            modifier = Modifier.weight(1f)
                        )
                        Checkbox(
                            checked = todo.isDone,
                            onCheckedChange = { isChecked ->
                                sampleTodos = sampleTodos.map {
                                    if (it.id == todo.id) it.copy(isDone = isChecked) else it
                                }
                            }
                        )
                        IconButton(onClick = {
                            sampleTodos = sampleTodos.filter { it.id != todo.id }
                        }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete task.")
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog){
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = {title, dueDate ->
                val newItem = ToDoItem(
                    id = (sampleTodos.maxOfOrNull { it.id } ?: 0) + 1,
                    title = title,
                    dueDate = dueDate,
                    isDone = false
                )
                sampleTodos = sampleTodos + newItem
                showAddDialog = false
            }
        )
    }
}