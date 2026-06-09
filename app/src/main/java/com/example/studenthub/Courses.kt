package com.example.studenthub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Courses : AppCompatActivity() {
    lateinit var recyclerView: RecyclerView
    lateinit var list: ArrayList<Model>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_courses)
        recyclerView = findViewById(R.id.recyclerview)
        list= ArrayList()
        list.add(Model(R.drawable.img_1,"Android","Mobile OS","10:30 AM"))
        list.add(Model(R.drawable.img_2,"Kotlin","Programming","11:00 AM"))
        list.add(Model(R.drawable.img_3,"Java","Backend","12:15"))
        list.add(Model(R.drawable.img_4,"CSS","Styling","12:15"))
        list.add(Model(R.drawable.img_5,"HTML","Web Development","12:15"))
        list.add(Model(R.drawable.img_6,"C++","Programming","12:15"))
        list.add(Model(R.drawable.img_7,"C","Programming","12:15"))
        list.add(Model(R.drawable.img,"Python","Programming","12:15"))
        recyclerView.layoutManager= LinearLayoutManager(this)
        recyclerView.adapter=MyAdapter(list)
    }
}

data class Model(val image: Int, val title: String, val description: String, val time: String)

class MyAdapter(val list: ArrayList<Model>) : RecyclerView.Adapter<MyAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.image)
        val title: TextView = view.findViewById(R.id.title)
        val description: TextView = view.findViewById(R.id.description)
        val time: TextView = view.findViewById(R.id.time)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.course_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.image.setImageResource(item.image)
        holder.title.text = item.title
        holder.description.text = item.description
        holder.time.text = item.time
    }

    override fun getItemCount(): Int = list.size
}
