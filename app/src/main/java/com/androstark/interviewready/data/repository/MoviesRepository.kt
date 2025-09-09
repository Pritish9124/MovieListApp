package com.androstark.interviewready.data.repository

import com.androstark.interviewready.data.model.MovieDetails
import com.androstark.interviewready.data.model.MovieResults
import com.androstark.interviewready.network.ApiService

interface MoviesRepository {
   suspend fun getMovies(query: String): MovieResults
   suspend fun getMovieDetails(imdbId: String): MovieDetails
}

class MoviesRepositoryImpl(private val apiService: ApiService) : MoviesRepository {
    override suspend fun getMovies(query: String): MovieResults {
       return apiService.getMovies(query)
    }

    override suspend fun getMovieDetails(imdbId: String): MovieDetails {
       return apiService.getMovieDetails(imdbId)
    }

}