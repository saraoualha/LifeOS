package com.example.lifeos.feature.habits.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lifeos.feature.habits.data.HabitType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHabitDialog(
    onDismiss: () -> Unit,
    onConfirm: (name: String, type: HabitType, targetCount: Int?) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf(HabitType.BOOLEAN) }
    var targetText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Habit") },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("Habit name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row {
                    Row(
                        modifier = Modifier.selectable(
                            selected = type == HabitType.BOOLEAN,
                            onClick = { type = HabitType.BOOLEAN }
                        )
                    ) {
                        RadioButton(
                            selected = type == HabitType.BOOLEAN,
                            onClick = { type = HabitType.BOOLEAN }
                        )
                        Text("Yes/No")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.selectable(
                            selected = type == HabitType.COUNT,
                            onClick = { type = HabitType.COUNT }
                        )
                    ) {
                        RadioButton(
                            selected = type == HabitType.COUNT,
                            onClick = { type = HabitType.COUNT }
                        )
                        Text("Count-based")
                    }
                }

                if (type == HabitType.COUNT) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = targetText,
                        onValueChange = { targetText = it },
                        placeholder = { Text("Target (e.g. 8)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (name.isNotBlank()) {
                    val target = if (type == HabitType.COUNT) targetText.toIntOrNull() else null
                    onConfirm(name, type, target)
                }
            }) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }

    )
}
@Preview
@Composable
fun AddHabitDialogPreview() {
    AddHabitDialog(
        onDismiss = {},
        onConfirm = { _, _, _ -> }
    )
}