package com.project.addwordsinalist

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class NoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.note_view)
    }

    fun setTitle(title:String){
        val myNoteTitle = findViewById<TextView>(R.id.NoteTitle)
        myNoteTitle.text = title
    }

    fun setDescription(description:String){
        val myNoteDescription = findViewById<TextView>(R.id.NoteDesc)
        myNoteDescription.text = description
    }
}