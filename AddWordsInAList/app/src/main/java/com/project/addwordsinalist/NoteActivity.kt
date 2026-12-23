package com.project.addwordsinalist

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class NoteActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.note_activity)

        dbHelper = DatabaseHelper(this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun onSaveNote(view: View) {
        val myTitleTextView = findViewById<TextView>(R.id.titleId)
        val myDescriptionTextView = findViewById<TextView>(R.id.descriptionId)

        val titleText:String = myTitleTextView.text.toString()
        val descriptionText:String = myDescriptionTextView.text.toString()

        Toast.makeText(applicationContext, "Save Button!!\n" + title, Toast.LENGTH_SHORT).show()

        // val newNote = Note(titleText, descriptionText, notes.size)
        // notes.add(newNote)
        // arrayAdapter.notifyDataSetChanged()

        // Insert Notes on DataBase
        val newNoteSQL = NoteModel(title = titleText, content = descriptionText)
        val insertedId = dbHelper.insertNote(newNoteSQL)

        // Make an update of the list to refesh the listview
        // loadDatabaseItems(dbHelper)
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