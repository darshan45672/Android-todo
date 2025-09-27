package com.example.todoapp

data class Todo(
    val id: String = "",
    val task: String = "",
    val isDone: Boolean = false
)