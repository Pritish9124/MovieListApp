package com.androstark.interviewready.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.androstark.interviewready.ui.movieDetails.MoviesDetailsScreen
import com.androstark.interviewready.ui.movieDetails.MoviesDetailsViewModel
import com.androstark.interviewready.ui.moviesHome.MoviesHomeScreen
import com.androstark.interviewready.ui.moviesHome.MoviesHomeViewModel
import com.androstark.interviewready.ui.navigation.ScreenRoutes
import com.androstark.interviewready.ui.theme.InterviewReadyTheme

//A->B


class MainActivity : ComponentActivity() {

    private val moviesViewmodel: MoviesHomeViewModel by viewModels {
        MoviesHomeViewModel.Factory
    }

    private val moviesDetailsViewmodel: MoviesDetailsViewModel by viewModels {
        MoviesDetailsViewModel.Factory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge()
        setContent {
            InterviewReadyTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = ScreenRoutes.MovieHomeScreen.route
                ) {
                    composable(ScreenRoutes.MovieHomeScreen.route) { backStack ->
                        MoviesHomeScreen(navController, moviesViewmodel)
                    }

                    composable(
                        ScreenRoutes.MovieDetails.route,
                        arguments = listOf(
                            navArgument("imdbId") { type = NavType.StringType }
                        )
                    ) {
                        val imdbId = navController.currentBackStackEntry?.arguments?.getString("imdbId") ?: ""
                        MoviesDetailsScreen(
                            movieId = imdbId,
                            viewModel = moviesDetailsViewmodel
                        )
                    }
                }
            }
        }
    }
}



