package com.example.todoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddOrEditToDoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "EXTRA_ID"
        const val EXTRA_TITLE = "EXTRA_TITLE"
        const val EXTRA_DESC = "EXTRA_DESC"
    }

    private lateinit var txtTitle: EditText
    private lateinit var txtDescription: EditText
    private lateinit var btnAdd: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_to_do)
        init()
    }

    private fun init() {
        bindViews()

        val inputIntent = intent
        //if we have id so its edit page
        if (inputIntent.hasExtra(EXTRA_ID)) {
            title = "Edit ToDo"
            btnAdd.text = "Update Data"
            txtTitle.setText(inputIntent.getStringExtra(EXTRA_TITLE))
            txtDescription.setText(inputIntent.getStringExtra(EXTRA_DESC))
        } else { //if we don't have id it's add page
            title = "Add ToDo"
            btnAdd.text = "Add New Item"
        }

        btnAdd.setOnClickListener {
            //we get data from edit text and check it
            val title = txtTitle.text.toString()
            val description = txtDescription.text.toString()
            if (title == "" || description == "") {
                Toast.makeText(this, "Pleas fill Title and Description", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent()
            intent.putExtra(EXTRA_TITLE, title)
            intent.putExtra(EXTRA_DESC, description)

            val id = inputIntent.extras?.getInt(EXTRA_ID, -1)
            if (id != -1) {
                intent.putExtra(EXTRA_ID, id)
            }

            setResult(RESULT_OK, intent)
            finish()
        }
    }

    private fun bindViews() {
        txtTitle = findViewById(R.id.txtTitle)
        txtDescription = findViewById(R.id.txtDescription)
        btnAdd = findViewById(R.id.btnAdd)
    }
}