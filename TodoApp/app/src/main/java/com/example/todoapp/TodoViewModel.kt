package com.example.todoapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.*

class TodoViewModel : ViewModel() {
    private val repository = TodoRepository()

    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos

    fun loadTodos() {
        viewModelScope.launch {
            _todos.value = repository.getTodos()
        }
    }

    fun addTodo(task: String) {
        val todo = Todo(
            id = UUID.randomUUID().toString(),
            task = task,
            isDone = false
        )
        viewModelScope.launch {
            repository.addTodo(todo)
            loadTodos()
        }
    }

    fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            repository.updateTodo(todo)
            loadTodos()
        }
    }

    fun deleteTodo(id: String) {
        viewModelScope.launch {
            repository.deleteTodo(id)
            loadTodos()
        }
    }
}