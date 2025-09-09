package com.androstark.interviewready.ui.movieDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.androstark.interviewready.data.model.MovieDetails
import com.androstark.interviewready.data.repository.MoviesRepository
import com.androstark.interviewready.data.repository.MoviesRepositoryImpl
import com.androstark.interviewready.network.RetrofitBuilder
import com.androstark.interviewready.ui.UiState
import com.androstark.interviewready.ui.moviesHome.MoviesHomeViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MoviesDetailsViewModel(private val repository: MoviesRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<MovieDetails>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()


    fun getMovieDetails(imdbId: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val movieDetails = repository.getMovieDetails(imdbId)
                _uiState.value = UiState.Success(movieDetails)
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Something went wrong")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                MoviesDetailsViewModel(
                    repository = MoviesRepositoryImpl(RetrofitBuilder.apiService)
                )
            }
        }
    }
}