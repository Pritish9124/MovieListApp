package com.androstark.interviewready.ui.moviesHome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.androstark.interviewready.data.model.Search
import com.androstark.interviewready.data.repository.MoviesRepository
import com.androstark.interviewready.data.repository.MoviesRepositoryImpl
import com.androstark.interviewready.network.RetrofitBuilder
import com.androstark.interviewready.ui.UiState
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch


@OptIn(FlowPreview::class)
class MoviesHomeViewModel(private val moviesRepository: MoviesRepository) : ViewModel() {


    private val _query = MutableStateFlow("titanic")
    val query = _query.asStateFlow()
    private val _uiState = MutableStateFlow<UiState<List<Search>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()


    init {
        viewModelScope.launch {
            query.debounce(500)
                .collectLatest { query ->
                    getMovies(query)
                }
        }
    }

    fun updateQuery(query: String) {
        _query.value = query
    }

    suspend fun getMovies(query: String) {
        if (query.isEmpty()) {
            _uiState.value = UiState.Error("Query cannot be empty")
            return
        }

        _uiState.value = UiState.Loading

        try {
            val movieResponse = moviesRepository.getMovies(query)
            val movies = movieResponse.search?.filterNotNull()
            if (movieResponse.response == "True" && movies != null && movies.isNotEmpty()) {
                _uiState.value = UiState.Success(movies)
            } else {
                _uiState.value = UiState.Error("No movies found")
            }
        }catch (e: Exception) {
            _uiState.value = UiState.Error("Something went wrong")
        }

    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                MoviesHomeViewModel(
                    moviesRepository = MoviesRepositoryImpl(RetrofitBuilder.apiService)
                )
            }
        }
    }

}