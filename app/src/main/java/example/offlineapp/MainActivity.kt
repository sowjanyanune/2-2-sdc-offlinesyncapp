package example.offlineapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import example.offlineapp.data.Note
import example.offlineapp.database.AppDatabase
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val inputNote = findViewById<EditText>(R.id.inputNote)
        val addBtn = findViewById<Button>(R.id.addBtn)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        db = AppDatabase.getDatabase(this)

        adapter = NoteAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Load existing notes
        loadNotes()

        // Add note
        addBtn.setOnClickListener {
            val text = inputNote.text.toString()

            if (text.isNotEmpty()) {
                GlobalScope.launch(Dispatchers.IO) {
                    db.noteDao().insert(Note(text = text))

                    withContext(Dispatchers.Main) {
                        inputNote.text.clear()
                        loadNotes()
                        Toast.makeText(this@MainActivity, "Saved Offline", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Enter note first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadNotes() {
        GlobalScope.launch(Dispatchers.IO) {
            val notes = db.noteDao().getAllNotes()

            withContext(Dispatchers.Main) {
                adapter.updateData(notes)
            }
        }
    }
}