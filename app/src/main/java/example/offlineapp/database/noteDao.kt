package example.offlineapp.database

import androidx.room.*
import example.offlineapp.data.Note

@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note)

    @Update
    suspend fun update(note: Note)

    @Query("SELECT * FROM Note")
    suspend fun getAllNotes(): List<Note>

    @Query("SELECT * FROM Note WHERE isSynced = 0")
    suspend fun getUnsyncedNotes(): List<Note>
}