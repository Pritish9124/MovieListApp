package com.androstark.interviewready.data.model

import com.google.gson.annotations.SerializedName

data class MovieResults(
    @SerializedName("Search")
    val search: List<Search?>?,
    @SerializedName("totalResults")
    val totalResults: String?,
    @SerializedName("Response")
    val response: String?
)

data class Search(
    @SerializedName("Title")
    val title: String?,
    @SerializedName("Year")
    val year: String?,
    @SerializedName("imdbID")
    val imdbID: String?,
    @SerializedName("Type")
    val type: String?,
    @SerializedName("Poster")
    val poster: String?
)