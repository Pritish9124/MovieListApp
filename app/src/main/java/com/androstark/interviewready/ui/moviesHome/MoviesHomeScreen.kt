package com.androstark.interviewready.ui.moviesHome

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.androstark.interviewready.ui.UiState
import com.androstark.interviewready.ui.navigation.ScreenRoutes


@Composable
fun MoviesHomeScreen(navController: NavHostController, viewModel: MoviesHomeViewModel) {

    val uiState = viewModel.uiState.collectAsState()
    val query = viewModel.query.collectAsState()

    Column(Modifier.fillMaxSize()) {
        TextField(
            value = query.value,
            onValueChange = { viewModel.updateQuery(it) },
            label = { Text("Enter movie name to search") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            when (uiState.value) {
                is UiState.Loading -> {
                    ProgressIndicator()
                }

                is UiState.Error -> {
                    val error = uiState.value as UiState.Error
                    ErrorScreen(error.message)
                }

                is UiState.Success -> {
                    val movies = (uiState.value as? UiState.Success)?.data
                    movies?.let {
                        LazyColumn {
                            items(it) { movie ->
                                MovieItemComposable(
                                    title = movie.title,
                                    poster = movie.poster,
                                    year = movie.year,
                                ) {
                                    val imdbId = movie.imdbID ?: ""
                                    navController.navigate(ScreenRoutes.MovieDetails.createRoute(imdbId))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
 fun BoxScope.ErrorScreen(message:String) {
    Text(modifier = Modifier.align(Alignment.Center), text = message)
}

@Composable
 fun BoxScope.ProgressIndicator() {
    CircularProgressIndicator(
        modifier = Modifier.align(Alignment.Center)
    )
}

@Composable
fun MovieItemComposable(
    title: String?,
    poster: String?,
    year: String?,
    onMovieClick: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .clickable(onClick = { onMovieClick?.invoke() })
            .fillMaxWidth()
            .height(250.dp)
            .padding(8.dp)
    ) {
        AsyncImage(
            model = poster,
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .background(color = Color.Black.copy(alpha = 0.5f))
                .padding(8.dp)
        ) {
            Text(
                text = title ?: "",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = year ?: "",
                fontSize = 14.sp,
                color = Color.White,
            )
        }
    }
}
