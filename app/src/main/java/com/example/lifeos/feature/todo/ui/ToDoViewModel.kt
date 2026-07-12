package com.example.lifeos.feature.todo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lifeos.feature.todo.data.ToDoDao
import com.example.lifeos.feature.todo.data.ToDoItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.LocalDate

class ToDoViewModel(private val dao: ToDoDao) : ViewModel() {

    // Exposes the live-updating list from Room directly.
    val todos: Flow<List<ToDoItem>> = dao.getAllTodos()

    // Direct call to our Room DAO.
    fun addTodo(title: String, dueDate: LocalDate?) {
        viewModelScope.launch {
            dao.insertTodo(ToDoItem(title = title, dueDate = dueDate, isDone = false))
        }
    }

    fun editTodo(todo: ToDoItem, newTitle: String, newDueDate: LocalDate?){
        viewModelScope.launch {
            dao.updateTodo(todo.copy(title = newTitle, dueDate = newDueDate))
        }
    }

    fun toggleDone(todo: ToDoItem) {
        viewModelScope.launch {
            dao.updateTodo(todo.copy(isDone = !todo.isDone))
        }
    }

    fun deleteTodo(todo: ToDoItem) {
        viewModelScope.launch {
            dao.deleteTodo(todo)
        }
    }

    fun categorize(date: LocalDate?): String {
        if (date == null) return "No due date"
        val today = LocalDate.now()
        return when {
            date.isEqual(today) -> "Today"
            date.isEqual(today.plusDays(1)) -> "Tomorrow"
            date.isBefore(today) -> "Overdue"
            date.isBefore(today.plusWeeks(1)) -> "This Week"
            else -> "Later"
        }
    }

}

// Helper that passes 'ToDoDao' to 'ToDoViewModel'.
class ToDoViewModelFactory(private val dao: ToDoDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ToDoViewModel(dao) as T
    }
}
