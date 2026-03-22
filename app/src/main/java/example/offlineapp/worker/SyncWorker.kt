package example.offlineapp.worker

import android.content.Context
import androidx.work.*
import example.offlineapp.database.AppDatabase
import example.offlineapp.repository.NoteRepository

class SyncWorker(context: Context, params: WorkerParameters)
    : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        val db = AppDatabase.getDatabase(applicationContext)
        val repo = NoteRepository(db.noteDao())

        repo.syncNotes()

        return Result.success()
    }
}