package com.example.mynotes // (Sesuaikan nama package kamu)

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle: EditText = findViewById(R.id.et_note_title)
        val etContent: EditText = findViewById(R.id.et_note_content)
        val rgPriority: RadioGroup = findViewById(R.id.rg_priority)
        val btnSave: Button = findViewById(R.id.btn_save_note)


        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()


            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Judul dan Isi tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val selectedRadioId = rgPriority.checkedRadioButtonId
            val selectedRadioButton: RadioButton = findViewById(selectedRadioId)
            val priority = selectedRadioButton.text.toString()


            val newNote = Note(title, content, priority)


            NoteRepository.noteList.add(newNote)


            Toast.makeText(this, "Catatan disimpan!", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}