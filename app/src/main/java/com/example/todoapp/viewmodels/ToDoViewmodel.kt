package com.example.todoapp.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.todoapp.models.ToDo
import com.example.todoapp.repositories.ToDoRepository

//we do our checking and another work like geting all data and combine them in viewmodel
//we connect repository and to Activity with viewmodel
class ToDoViewmodel(application: Application) : AndroidViewModel(application) {
    private var repository = ToDoRepository(application)
    private var allToDoList = repository.getAllToDos()

    suspend fun insert(toDo: ToDo) {
        repository.insertToDo(toDo)
    }


    suspend fun update(toDo: ToDo) {
        if (toDo.id < 0) return
        repository.updateToDo(toDo)
    }

    suspend fun delete(toDo: ToDo) {
        if (toDo.id < 0) return
        repository.deleteToDo(toDo)
    }

    fun getAllData(): LiveData<List<ToDo>> {
        return allToDoList
    }
}