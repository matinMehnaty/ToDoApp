package com.example.todoapp.repositories

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.todoapp.dao.ToDoDao
import com.example.todoapp.db.ToDoDatabase
import com.example.todoapp.models.ToDo

//we connect the dao to repository and do our work here
class ToDoRepository(application: Application) {

    private var toDoDao: ToDoDao
    private var allToDoList: LiveData<List<ToDo>>

    init {
        val database = ToDoDatabase.getInstance(application)
        toDoDao = database.toDoDao()//we get our dao here
        allToDoList = toDoDao.getAllToDos()//we get our allToDo here
    }
    //we write another function with dao here
    suspend fun insertToDo(toDo: ToDo) {
        toDoDao.insertToDo(toDo)
    }

    suspend fun updateToDo(toDo: ToDo) {
        toDoDao.updateToDo(toDo)
    }

    suspend fun deleteToDo(toDo: ToDo) {
        toDoDao.deleteToDo(toDo)
    }

    //we return our allToDo here
    fun getAllToDos(): LiveData<List<ToDo>> {
        return allToDoList
    }
}