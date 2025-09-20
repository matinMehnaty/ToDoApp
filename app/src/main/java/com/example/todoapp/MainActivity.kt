package com.example.todoapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.adaptres.RecyclerAdapter
import com.example.todoapp.handlers.SwipeToDeleteCallback
import com.example.todoapp.models.ToDo
import com.example.todoapp.viewmodels.ToDoViewmodel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fab: FloatingActionButton
    private lateinit var toDoViewmodel: ToDoViewmodel
    private lateinit var adapter: RecyclerAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        init()
    }

    private fun init() {
        bindViews()
        //we set the adapter
        val layoutManager = LinearLayoutManager(this)
        recyclerView.layoutManager = layoutManager
        adapter = RecyclerAdapter(this)
        recyclerView.adapter = adapter

        //we get viewmodel
        toDoViewmodel =
            ViewModelProvider(this)[ToDoViewmodel::class.java]//we get our viewmodel from ViewModelProvider()
        toDoViewmodel.getAllData()
            .observe(this) {// .observe mean that look at data and when data changed will call this lambda function
                adapter.setDataList(it)//we chang the data when data chang
            }

        //we make a value that when we get result from another activity what happen
        val addNewToDoResultActivity =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    val data = result.data ?: return@registerForActivityResult//if the data was null
                    val title = data.getStringExtra(AddOrEditToDoActivity.EXTRA_TITLE)
                    val description = data.getStringExtra(AddOrEditToDoActivity.EXTRA_DESC)
                    val todo = ToDo(title = title!!, description = description!!, done = false)
                    MainScope().launch { toDoViewmodel.insert(todo) } //we call a suspend function in Main Scop
                    Toast.makeText(this, "new item added successfully", Toast.LENGTH_SHORT).show()
                }
            }

        fab.setOnClickListener {
            val intent = Intent(this, AddOrEditToDoActivity::class.java)
            addNewToDoResultActivity.launch(intent) //we launch our activity for result and give our intent
        }


        //when we swipe a item it will delete with this code
        val swipeHandler = object :
            SwipeToDeleteCallback(this) { //we generate a object of this class and override this function
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                MainScope().launch { toDoViewmodel.delete(adapter.getToDo(viewHolder.adapterPosition)) }
                Toast.makeText(this@MainActivity, "todo item deleted", Toast.LENGTH_SHORT).show()
            }
        }
        val itemTouchHelper = ItemTouchHelper(swipeHandler)
        itemTouchHelper.attachToRecyclerView(recyclerView)

        //we make a value when we click to item for edit and update the item
        val editToDoResultActivity =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    val data = result.data ?: return@registerForActivityResult//if the data was null
                    val id = data.getIntExtra(AddOrEditToDoActivity.EXTRA_ID, -1)
                    if (id == -1) {
                        Toast.makeText(this, "Invalid data", Toast.LENGTH_SHORT).show()
                        return@registerForActivityResult
                    }
                    val title = data.getStringExtra(AddOrEditToDoActivity.EXTRA_TITLE)
                    val description = data.getStringExtra(AddOrEditToDoActivity.EXTRA_DESC)
                    val todo =
                        ToDo(title = title!!, description = description!!, done = false, id = id)
                    MainScope().launch { toDoViewmodel.update(todo) } //we call a suspend function in Main Scop
                    Toast.makeText(this, "new item added successfully", Toast.LENGTH_SHORT).show()
                }
            }

        //when we click a item will open the intent edit and we wait for result next we do our work
        //we initiate the value in recycler adapter with this interface object that we have made
        adapter.setOnItemClickListener(object : RecyclerAdapter.OnItemClickListener {
            //we make a object of this interface and override this function
            override fun onItemClick(toDo: ToDo) {
                val intent = Intent(this@MainActivity, AddOrEditToDoActivity::class.java)
                //we send the data item to edit intent
                intent.putExtra(AddOrEditToDoActivity.EXTRA_DESC, toDo.description)
                intent.putExtra(AddOrEditToDoActivity.EXTRA_TITLE, toDo.title)
                intent.putExtra(AddOrEditToDoActivity.EXTRA_ID, toDo.id)
                editToDoResultActivity.launch(intent)
            }
        })

        //we set this interface when we click on checkbox
        adapter.setOnStateChangeListener(object : RecyclerAdapter.OnDoneStateChangeListener {
            override fun onStateChanged(toDo: ToDo, isChecked: Boolean) {
                toDo.done = isChecked
                MainScope().launch { toDoViewmodel.update(toDo) }
            }
        })
    }

    private fun bindViews() {
        recyclerView = findViewById(R.id.recyclerView)
        fab = findViewById(R.id.fab)
    }
}