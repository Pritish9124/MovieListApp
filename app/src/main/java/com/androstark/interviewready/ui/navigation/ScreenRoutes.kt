package com.androstark.interviewready.ui.navigation


sealed class ScreenRoutes(val route: String) {
    object MovieHomeScreen: ScreenRoutes("movieHome")
    object MovieDetails: ScreenRoutes("movieDetails/{imdbId}"){
        fun createRoute(imdbId: String): String {
            return "movieDetails/$imdbId"
        }
    }
}