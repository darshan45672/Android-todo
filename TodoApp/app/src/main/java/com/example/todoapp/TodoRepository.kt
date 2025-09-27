package com.example.todoapp

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class TodoRepository {
    private val db = FirebaseFirestore.getInstance()
    private val todosCollection = db.collection("todos")

    suspend fun addTodo(todo: Todo) {
        todosCollection.document(todo.id).set(todo).await()
    }

    suspend fun updateTodo(todo: Todo) {
        todosCollection.document(todo.id).set(todo).await()
    }

    suspend fun deleteTodo(id: String) {
        todosCollection.document(id).delete().await()
    }

    suspend fun getTodos(): List<Todo> {
        return todosCollection.get().await().toObjects(Todo::class.java)
    }
}