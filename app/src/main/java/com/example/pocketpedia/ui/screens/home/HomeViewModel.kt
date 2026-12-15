package com.example.pocketpedia.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pocketpedia.data.model.TriviaItemDto
import com.example.pocketpedia.data.repository.TriviaRepository
import com.example.pocketpedia.model.Difficulty
import com.example.pocketpedia.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: TriviaRepository = TriviaRepository()
): ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<TriviaItemDto>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<TriviaItemDto>>> = _uiState.asStateFlow()

    init {
        loadTrivia()
    }

    fun loadTrivia(difficulty: Difficulty? = null) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading

            val result = repository.fetchTrivia(difficulty = difficulty)

            _uiState.value = result.fold(
                onSuccess = { items -> UiState.Success(items)},
                onFailure = { error -> UiState.Error(error.localizedMessage ?: "Unknown error occurred")}
            )
        }
    }
}