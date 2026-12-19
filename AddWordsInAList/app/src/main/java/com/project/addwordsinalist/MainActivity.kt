package com.project.addwordsinalist

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemClickListener
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    lateinit var arrayAdapter: ArrayAdapter<*>
    private val notes = mutableListOf<Note>()

    /*private var listener: OnItemClickListener? = null

    fun setOnItemClickListener(listener: OnItemClickListener?) {
        this.listener = listener
    }

    interface OnItemClickListener {
        fun onItemClick(position: Int)
        fun onDeleteClick(position: Int)
    }*/

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        dbHelper = DatabaseHelper(this)

        loadDatabaseItems(dbHelper)
        // Add initial item(s)
        // notes.add(Note("Sample Title", "Sample Description", 0))
        // R.layout.note_view
        //listView = findViewById(R.id.word_list)

        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        // listView.adapter = arrayAdapter


        /*listView.setOnItemClickListener(object : OnItemClickListener {
            override fun onItemClick(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                //step 8 getting value form list
                val value: String = adapter.getItem(position).toString()
                Toast.makeText(getApplicationContext(), value, Toast.LENGTH_SHORT).show()
            }
        })*/

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            notes
        )

        setupListClickListener(listView, notes)
    }

    fun onSave(view: View) {
        val myTitleTextView = findViewById<TextView>(R.id.titleId)
        val myDescriptionTextView = findViewById<TextView>(R.id.descriptionId)

        val titleText:String = myTitleTextView.text.toString()
        val descriptionText:String = myDescriptionTextView.text.toString()

        // Toast.makeText(applicationContext, "Save Button!!\n" + title, Toast.LENGTH_SHORT).show()

        // val newNote = Note(titleText, descriptionText, notes.size)
        // notes.add(newNote)
        // arrayAdapter.notifyDataSetChanged()

        // Insert Notes on DataBase
        val newNoteSQL = NoteModel(title = titleText, content = descriptionText)
        val insertedId = dbHelper.insertNote(newNoteSQL)

        loadDatabaseItems(dbHelper)
    }

    fun onReadItems(view: View){
        val allNotes = dbHelper.getAllNotes()
        for (note in allNotes) {
            // @Log testing Data Base
            Log.d("SQLite", "ID: ${note.id} | Title: ${note.title}")
        }

        // listView = findViewById(R.id.word_list)

        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, allNotes)
        // listView.adapter = arrayAdapter
        loadDatabaseItems(dbHelper)
    }

    fun onDeleteNote(view: View){
        val rowView = view.parent as View

        // Find the hidden TextView inside that specific row
        val idTextView = rowView.findViewById<TextView>(R.id.noteId)
        val noteId = idTextView.text.toString().toIntOrNull()

        if (noteId != null) {
            // Delete from our SQLite database
            dbHelper.deleteNote(noteId)

            // Remove from your list and refresh the ListView
            loadDatabaseItems(dbHelper)
        }
    }

    fun loadDatabaseItems(databaseHelper: DatabaseHelper){
        val allNotes = databaseHelper.getAllNotes()

        listView = findViewById(R.id.word_list)

        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, allNotes)
        // listView.adapter = arrayAdapter


        /*
			//@Example of Note
			val notesList = mutableListOf(
            	Note("Groceries", "Buy milk, eggs, and bread", 0),
            	Note("Meeting", "Project sync at 3:00 PM", 1),
            	Note("Workout", "30 minutes of cardio", 2)
        	)
		*/

        val notesList = mutableListOf<Note>()

        for (note in allNotes) {
            // @Log testing Data Base
            // Log.d("SQLite", "ID: ${note.id} | Title: ${note.title}")
            notesList.add(Note(note.title, note.content, note.id))
        }
        // Attach the custom adapter
        val adapter = NoteAdapter(this, notesList)
        listView.adapter = adapter
    }

    fun onDeleteItem(view: View){

    }
    private fun setupListClickListener(listView: ListView, notes: List<Note>) {
        listView.setOnItemClickListener { _, _, position, _ ->

            val value: String = listView.adapter.getItem(position).toString()
            Toast.makeText(getApplicationContext(), value, Toast.LENGTH_SHORT).show()
            // val selectedNote = notes[position]
            // openNoteView(selectedNote)
        }
    }

    private fun openNoteView(note: Note) {

        /*
        val intent = Intent(this, NoteActivity::class.java).apply {
            putExtra("NOTE_TITLE", note.title)
            putExtra("NOTE_DESCRIPTION", note.description)
        }
        startActivity(intent)*/
    }


}