package com.example.todoapp.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

//we make our model and entity here with data class
@Entity //we give this annotation processor from room to make a table and entity for us
//room is a ORM that make our work easier
data class ToDo(
    //another annotation processor
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    var title: String,
    var description: String,
    var done: Boolean,
    //also we can use this for give new name column
    //@ColumnInfo(name = "ttl") val title: String
)