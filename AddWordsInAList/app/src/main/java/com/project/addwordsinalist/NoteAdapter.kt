package com.project.addwordsinalist

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class NoteAdapter(context: Context, private val notes: List<Note>)
    : ArrayAdapter<Note>(context, 0, notes) {

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.note_view, parent, false)

        val currentNote = notes[position]

        val titleTextView = view.findViewById<TextView>(R.id.NoteTitle)
        val descTextView = view.findViewById<TextView>(R.id.NoteDesc)
        val idNoteView = view.findViewById<TextView>(R.id.noteId)

        titleTextView.text = currentNote.title
        descTextView.text = currentNote.description
        idNoteView.text = currentNote.id.toString()

        return view
    }
}