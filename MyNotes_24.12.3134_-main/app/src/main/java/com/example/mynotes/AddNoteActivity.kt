package com.example.mynotes

import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mynotes.databinding.ActivityAddNoteBinding

class AddNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSave.setOnClickListener {
            val title = binding.editTextTitle.text.toString().trim()
            val content = binding.editTextContent.text.toString().trim()
            val selectedPriorityId = binding.radioGroupPriority.checkedRadioButtonId

            if (title.isEmpty()) {
                Toast.makeText(this, "Judul tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (content.isEmpty()) {
                Toast.makeText(this, "Isi catatan tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedPriorityId == -1) {
                Toast.makeText(this, "Silakan pilih prioritas", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val priority = findViewById<RadioButton>(selectedPriorityId).text.toString()

            NoteRepository.notes.add(Note(title, content, priority))
            Toast.makeText(this, "Catatan disimpan", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
