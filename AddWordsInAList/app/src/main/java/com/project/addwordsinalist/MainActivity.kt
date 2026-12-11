package com.project.addwordsinalist

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Add initial item(s)
        // notes.add(Note("Sample Title", "Sample Description", 0))
        // R.layout.note_view
        listView = findViewById(R.id.word_list)

        // arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        arrayAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes)
        listView.adapter = arrayAdapter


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

        val title:String = myTitleTextView.text.toString()
        val description:String = myDescriptionTextView.text.toString()

        // Toast.makeText(applicationContext, "Save Button!!\n" + title, Toast.LENGTH_SHORT).show()

        val newNote = Note(title, description, notes.size)
        notes.add(newNote)
        arrayAdapter.notifyDataSetChanged()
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
        val intent = Intent(this, NoteActivity::class.java).apply {
            putExtra("NOTE_TITLE", note.title)
            putExtra("NOTE_DESCRIPTION", note.description)
        }
        startActivity(intent)
    }


}