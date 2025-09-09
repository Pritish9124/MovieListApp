package com.androstark.interviewready.network


import com.androstark.interviewready.data.model.MovieDetails
import com.androstark.interviewready.data.model.MovieResults
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query


const val API_KEY = "5489eb72"
const val API_URL = "https://www.omdbapi.com"

interface ApiService {
    @GET("/")
    suspend fun getMovies(
        @Query("s")
        query: String,
        @Query("apikey")
        apiKey: String = API_KEY
    ): MovieResults

    @GET("/")
    suspend fun getMovieDetails(
        @Query("i")
        imdbId: String,
        @Query("apikey")
        apiKey: String = API_KEY
    ): MovieDetails
}

object RetrofitBuilder{
    val apiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)
    }
}