package com.example.mynotes // (Sesuaikan nama package kamu)

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout untuk fragment ini
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val fab: FloatingActionButton = view.findViewById(R.id.fab_add_note)
        recyclerView = view.findViewById(R.id.recycler_view_notes)

        // 1. Setup FAB (Floating Action Button)
        fab.setOnClickListener {
            // Pindah ke AddNoteActivity pakai Explicit Intent
            val intent = Intent(activity, AddNoteActivity::class.java)
            startActivity(intent)
        }

        setupRecyclerView()

        return view
    }

    private fun setupRecyclerView() {

        noteAdapter = NoteAdapter(NoteRepository.noteList) { note ->

            val intent = Intent(activity, DetailActivity::class.java)


            intent.putExtra("EXTRA_TITLE", note.title)
            intent.putExtra("EXTRA_CONTENT", note.content)
            intent.putExtra("EXTRA_PRIORITY", note.priority)

            startActivity(intent)
        }


        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = noteAdapter
    }


    override fun onResume() {
        super.onResume()

        noteAdapter.notifyDataSetChanged()
    }
}