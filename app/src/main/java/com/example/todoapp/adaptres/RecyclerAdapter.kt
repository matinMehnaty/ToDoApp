package com.example.todoapp.adaptres

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.R
import com.example.todoapp.models.ToDo


//for adapter recyclerView we inherit RecyclerView.Adapter<and give our holder class that we write in main class>
//we have to override 3 function
class RecyclerAdapter(
    val context: Context
) : RecyclerView.Adapter<RecyclerAdapter.ToDoHolder>() {

    private val dataList = ArrayList<ToDo>()
    private lateinit var onItemClickListener: OnItemClickListener
    private lateinit var onDoneStateChangeListener: OnDoneStateChangeListener


    //we use DiffUtil in this codes
    //we use DiffUtil instead of notifyDataSetChanged()
    fun setDataList(list: List<ToDo>) {
        val recyclerDiffUtil = RecyclerDiffUtil(dataList, list)
        val diffResult = DiffUtil.calculateDiff(recyclerDiffUtil)
        dataList.clear()
        dataList.addAll(list)
        diffResult.dispatchUpdatesTo(this)//notifyDataSetChanged()
    }

    fun getToDo(position: Int): ToDo {
        return dataList[position]
    }

    inner class ToDoHolder(v: View) : RecyclerView.ViewHolder(v) {
        //here we initialize the value
        var checkbox: CheckBox = v.findViewById(R.id.checkBox)

        init {
            //when we click on one item :
            v.setOnClickListener {
                //we use the onItemClickListener that we initiate in main activity and call the function onItemClick and give the toDo that clicked on it
                onItemClickListener.onItemClick(dataList[adapterPosition])
            }
        }
    }

    //check the value if be null do this function to make view and give it to wordHolder to initialize tha values
    //this function call wordHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ToDoHolder {
        //inflate is our view that we first make layoutInflater with this code(LayoutInflater.from(context))
        val inflate = LayoutInflater.from(context)
            .inflate(R.layout.todo_item_layout, parent, false)//next we use inflater to get view
        return ToDoHolder(inflate)//we give view to wordHolder to initialize the value with view
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    @SuppressLint("SetTextI18n")
    //now we assign the values from date to the variables
    override fun onBindViewHolder(holder: ToDoHolder, position: Int) {
        val item = dataList[position]
        holder.checkbox.text = item.title
        holder.checkbox.isChecked = item.done
        //when we click on checkbox
        holder.checkbox.setOnCheckedChangeListener { buttonView, isChecked ->
            //we use this value that we init in main activity
            onDoneStateChangeListener.onStateChanged(item, isChecked)
        }
    }

    //click on item
    //we make a interface to override this function in main activity for click on item
    interface OnItemClickListener {
        fun onItemClick(toDo: ToDo)
    }

    //we set the interface here with the value
    fun setOnItemClickListener(onItemClickListener: OnItemClickListener) {
        this.onItemClickListener = onItemClickListener
    }

    //click on checkbox
    interface OnDoneStateChangeListener {
        fun onStateChanged(toDo: ToDo, isChecked: Boolean)
    }

    //we set the interface here with the value
    fun setOnStateChangeListener(onDoneStateChangeListener: OnDoneStateChangeListener) {
        this.onDoneStateChangeListener = onDoneStateChangeListener
    }
}