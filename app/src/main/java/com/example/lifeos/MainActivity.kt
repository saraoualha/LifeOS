package com.example.lifeos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lifeos.core.database.LifeOSDatabase
import com.example.lifeos.core.ui.theme.LifeOsTheme
import com.example.lifeos.feature.todo.ui.ToDoScreen
import com.example.lifeos.feature.todo.ui.ToDoViewModel
import com.example.lifeos.feature.todo.ui.ToDoViewModelFactory


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = LifeOSDatabase.getInstance(applicationContext)
        val todoViewModel = ToDoViewModelFactory(database.ToDoDao())

        setContent {
            LifeOsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel: ToDoViewModel = viewModel(factory = todoViewModel)
                    ToDoScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}