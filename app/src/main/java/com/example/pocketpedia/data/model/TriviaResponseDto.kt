package com.example.pocketpedia.data.model

import com.google.gson.annotations.SerializedName

data class TriviaResponseDto(
    @SerializedName("response_code") val responseCode: Int? = null,
    @SerializedName("results") val results: List<TriviaItemDto>
)

data class TriviaItemDto(
    @SerializedName("category") val category: String,
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("difficulty") val difficulty: String,
    @SerializedName("question") val question: String,
    @SerializedName("correct_answer") val correctAnswer: String,
    @SerializedName("incorrect_answers") val incorrectAnswers: List<String>
)