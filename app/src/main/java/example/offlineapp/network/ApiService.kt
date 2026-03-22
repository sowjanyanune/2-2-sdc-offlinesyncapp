package example.offlineapp.network

import example.offlineapp.data.Note
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("posts")
    suspend fun sendNote(@Body note: Note): Response<Unit>
}