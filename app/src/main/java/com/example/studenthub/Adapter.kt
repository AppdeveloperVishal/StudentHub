package com.example.studenthub

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class Adapter(
    private val context: Context,
    private val list: ArrayList<News>
) : BaseAdapter() {

    override fun getCount(): Int = list.size

    override fun getItem(position: Int): Any = list[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.homescreengrid, parent, false)
            holder = ViewHolder()
            holder.img = view.findViewById(R.id.gridimage)
            holder.title = view.findViewById(R.id.gridtext)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val news = list[position]
        holder.img.setImageResource(news.image)
        holder.title.text = news.title

        return view
    }

    private class ViewHolder {
        lateinit var img: ImageView
        lateinit var title: TextView
    }
}
