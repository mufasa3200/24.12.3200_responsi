package com.example.mynotes

object NoteRepository {

    val noteList = ArrayList<Note>()

    init {
        noteList.add(Note("Contoh Catatan", "Ini adalah isi dari catatan contoh.", "Normal"))
        noteList.add(Note("Tugas Responsi", "Selesaikan aplikasi MyNotes.", "Penting"))
    }
}