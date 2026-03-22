package example.offlineapp.repository

import example.offlineapp.data.Note
import example.offlineapp.database.NoteDao
import example.offlineapp.network.RetrofitInstance

class NoteRepository(private val dao: NoteDao) {

    suspend fun getAllNotes(): List<Note> = dao.getAllNotes()

    suspend fun insert(note: Note) {
        dao.insert(note)
    }

    suspend fun syncNotes() {
        val unsynced = dao.getUnsyncedNotes()

        for (note in unsynced) {
            val response = RetrofitInstance.api.sendNote(note)
            if (response.isSuccessful) {
                dao.update(note.copy(isSynced = true))
            }
        }
    }
}