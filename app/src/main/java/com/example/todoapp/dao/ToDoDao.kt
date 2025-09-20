package com.example.todoapp.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.todoapp.models.ToDo

//we make our DAO here (Data Access Object)
//DAO do our CRUD operation
//when we write this annotation the Room will check and implement this
@Dao //we write a interface Dao that Room make a file and inherit this interface and override this function and write query and code for our function and CRUD operation
interface ToDoDao {
    @Insert
    suspend fun insertToDo(toDo: ToDo)

    @Update
    suspend fun updateToDo(toDo: ToDo)

    @Delete
    suspend fun deleteToDo(toDo: ToDo)

    @Query("SELECT * FROM todo order by id asc")//also we can write query by yourself like that
    fun getAllToDos(): LiveData<List<ToDo>>
}