package com.example.studenthub

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity
import com.example.studenthub.News

class HomePage : AppCompatActivity() {

    lateinit var gridView: GridView
    lateinit var list: ArrayList<News>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_page)

        gridView = findViewById(R.id.heem)
        list = ArrayList()

        list.add(
            News(R.drawable.profile,"profile")
        )
        list.add(
            News(R.drawable.book,"Courses")
        )
        list.add(
            News(R.drawable.notes,"Notes")
        )
        list.add(
            News(R.drawable.music,"Music")
        )
        list.add(
            News(R.drawable.video,"Videos")
        )
        list.add(
            News(R.drawable.chat,"Chat")
        )
        list.add(
            News(R.drawable.settings,"Settings")
        )
        list.add(
            News(R.drawable.about,"About us ")
        )
        list.add(
            News(R.drawable.logout,"Logout")
        )

        val adapter = Adapter(this, list)
        gridView.adapter = adapter

        gridView.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = list[position]
            when (selectedItem.title) {
                "profile" -> {
                    val intent = Intent(this, Profile::class.java)
                    startActivity(intent)
                }
                "Videos" -> {
                    val intent = Intent(this, Video::class.java)
                    startActivity(intent)
                }
                "Music" -> {
                    val intent = Intent(this, Audio::class.java)
                    startActivity(intent)
                }
                "Chat" -> {
                    val intent = Intent(this, Chating::class.java)
                    startActivity(intent)
                }
                "Courses" -> {
                    val intent = Intent(this, Courses::class.java)
                    startActivity(intent)
                }
                "Logout" -> {
                    val intent = Intent(this, LoginPage::class.java)
                    startActivity(intent)
                    finish()
                }
                // Add other navigation logic here if needed
            }
        }
    }
}

