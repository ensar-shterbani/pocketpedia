package com.example.pocketpedia.data.repository

import com.example.pocketpedia.data.model.TriviaItemDto
import com.example.pocketpedia.data.remote.ApiService
import com.example.pocketpedia.data.remote.RetrofitClient
import com.example.pocketpedia.model.Difficulty

class TriviaRepository(
    private val apiService: ApiService = RetrofitClient.apiService
) {
    suspend fun fetchTrivia(amount: Int = 10, difficulty: Difficulty? = null): Result<List<TriviaItemDto>> {
        return try {
            val difficultyString = difficulty?.apiValue
            val response = apiService.getRandomTrivia(amount = amount, difficulty = difficultyString)
            if(response.responseCode == 0) {
                Result.success(response.results)
            } else {
                Result.failure(Exception("Failed to fetch trivial. Code: ${response.responseCode}"))
            }

        } catch(ex: Exception) {
            Result.failure(ex)
        }
    }
}