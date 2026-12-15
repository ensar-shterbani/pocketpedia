package com.example.pocketpedia.data.remote

import com.example.pocketpedia.data.model.TriviaResponseDto
import com.example.pocketpedia.model.Difficulty
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api.php")
    suspend fun getRandomTrivia(
        @Query("amount") amount: Int = 10,
        @Query("difficulty") difficulty: String? = null
    ): TriviaResponseDto

    companion object {
        const val BASE_URL = "https://opentdb.com/"
    }

}