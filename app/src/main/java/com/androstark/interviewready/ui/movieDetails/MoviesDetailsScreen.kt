package com.androstark.interviewready.ui.movieDetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.androstark.interviewready.ui.UiState
import com.androstark.interviewready.ui.moviesHome.ErrorScreen
import com.androstark.interviewready.ui.moviesHome.MovieItemComposable
import com.androstark.interviewready.ui.moviesHome.ProgressIndicator


@Composable
fun MoviesDetailsScreen(
    movieId: String ,
    viewModel: MoviesDetailsViewModel
) {

    val uiState = viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getMovieDetails(movieId)
    }

    Box(Modifier.fillMaxSize()) {
        when (val uiState = uiState.value) {
            is UiState.Loading -> {
                ProgressIndicator()
            }

            is UiState.Error -> {
                ErrorScreen(uiState.message)
            }

            is UiState.Success -> {

                Column(modifier = Modifier.fillMaxSize()) {
                    MovieItemComposable(
                        title = uiState.data.title,
                        poster = uiState.data.poster,
                        year = uiState.data.year,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${uiState.data.plot}")
                }
            }
        }
    }

}