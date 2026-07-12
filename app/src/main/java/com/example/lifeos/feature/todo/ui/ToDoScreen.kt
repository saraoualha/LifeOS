package com.example.lifeos.feature.todo.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lifeos.feature.todo.data.ToDoItem

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ToDoScreen(viewModel: ToDoViewModel) {

    // This is how Compose listens to a 'FLOW'.
    // 'collectAsState' converts the Flow into Compose state.
    val todos by viewModel.todos.collectAsState(initial = emptyList())
    // Sort by date, push tasks with no due date to the end.
    val groupedTodos = todos
        .sortedWith(compareBy(nullsLast()) { it.dueDate })
        .groupBy { viewModel.categorize(it.dueDate) }
    val categoryOrder = listOf("Overdue", "Today", "Tomorrow", "This Week", "Later", "No due date")

    var showAddDialog by remember { mutableStateOf(false) }
    var editingTodo by remember { mutableStateOf<ToDoItem?>(null) }
    var collapsedCategories by remember { mutableStateOf(setOf<String>()) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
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
        if (todos.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No tasks yet",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Tap + to add your first task",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            LazyColumn {
                categoryOrder.forEach { category ->
                    val itemsInCategory = groupedTodos[category]
                    if (!itemsInCategory.isNullOrEmpty()) {
                        // Check is this section is currently collapsed.
                        val isCollapsed = category in collapsedCategories
                        item {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .clickable {
                                        collapsedCategories = if (isCollapsed) {
                                            collapsedCategories - category
                                        } else {
                                            collapsedCategories + category
                                        }
                                    }
                            ) {
                                Icon(
                                    imageVector = if (isCollapsed) Icons.Filled.KeyboardArrowRight
                                    else Icons.Filled.KeyboardArrowDown,
                                    contentDescription = if (isCollapsed) "Expand" else "Collapse"
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = category,
                                    style = MaterialTheme.typography.titleMedium,
                                    modifier = Modifier.padding(8.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                HorizontalDivider(
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        // If this section is collapsed don't show it.
                        if (!isCollapsed) {
                            items(itemsInCategory, key = { it.id }) { todo ->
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
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .combinedClickable(
                                                    onClick = { /* todo add a description to the task */ },
                                                    onLongClick = { editingTodo = todo }
                                                )) {
                                            Text(text = todo.title)
                                            todo.dueDate?.let {
                                                Text(
                                                    text = it.toString(),
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            }
                                        }
                                        Checkbox(
                                            checked = todo.isDone,
                                            onCheckedChange = { viewModel.toggleDone(todo) }
                                        )
                                        // todo remove this and add swipe to delete func.
                                        IconButton(onClick = { viewModel.deleteTodo(todo) }) {
                                            Icon(
                                                Icons.Filled.Delete,
                                                contentDescription = "Delete task."
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, dueDate ->
                viewModel.addTodo(title, dueDate)
                showAddDialog = false
            }
        )
    }

    editingTodo?.let { todo ->
        AddTaskDialog(
            initialTitle = todo.title,
            initialDueDate = todo.dueDate,
            onDismiss = { editingTodo = null },
            onConfirm = { title, dueDate ->
                viewModel.editTodo(todo, title, dueDate)
                editingTodo = null
            }
        )
    }
}