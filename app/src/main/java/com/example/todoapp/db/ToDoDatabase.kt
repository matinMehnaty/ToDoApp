package com.example.todoapp.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todoapp.dao.ToDoDao
import com.example.todoapp.models.ToDo

//we make our database here and give our entity and dao
//each entity is a table that makes in our database
@Database(entities = [ToDo::class], version = 2)//this annotation makes file and implement and inherit this abstract class
abstract class ToDoDatabase : RoomDatabase() {

    //we return ToDoDao
    abstract fun toDoDao(): ToDoDao

    companion object {
        //we make our instance that is our database singleton that we can use it once
        private var instance: ToDoDatabase? = null

         fun getInstance(context: Context): ToDoDatabase {
            if (instance == null) {
                //we make our database and assign instance
                instance = Room.databaseBuilder(context, ToDoDatabase::class.java, "todo.db")
                    .fallbackToDestructiveMigration().build()
            }
            return instance as ToDoDatabase
        }
    }
}