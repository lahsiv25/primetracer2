package com.vishal.android.pl.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val id:Int,
    val title: String,
    val poster_path: String,
    var liked: Boolean = false
)