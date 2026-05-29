package com.vishal.android.pl.data.model

import kotlinx.serialization.Serializable

@Serializable
data class MovieData(
    val page:Int,
    val results: List<Movie>
)