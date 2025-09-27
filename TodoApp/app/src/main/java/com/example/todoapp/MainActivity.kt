package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val todoViewModel: TodoViewModel = viewModel()
            val todos by todoViewModel.todos.collectAsState()

            var newTask by remember { mutableStateOf("") }

            LaunchedEffect(Unit) {
                todoViewModel.loadTodos()
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextField(
                        value = newTask,
                        onValueChange = { newTask = it },
                        placeholder = { Text("Enter task") },
                        modifier = Modifier.weight(1f)
                    )
                    Button(onClick = {
                        if(newTask.isNotBlank()) {
                            todoViewModel.addTodo(newTask)
                            newTask = ""
                        }
                    }) {
                        Text("Add")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn {
                    items(todos) { todo ->
                        TodoItem(todo = todo, onToggle = {
                            todoViewModel.updateTodo(todo.copy(isDone = !todo.isDone))
                        }, onDelete = {
                            todoViewModel.deleteTodo(todo.id)
                        })
                    }
                }
            }
        }
    }
}

@Composable
fun TodoItem(todo: Todo, onToggle: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Checkbox(
                checked = todo.isDone,
                onCheckedChange = { onToggle() }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(todo.task)
        }
        Button(onClick = { onDelete() }) {
            Text("Delete")
        }
    }
}