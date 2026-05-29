package com.vishal.android.pl.data

import com.vishal.android.pl.data.model.Movie

object local {

    var liked: MutableSet<Int> = mutableSetOf()
    var latestMovies: List<Movie> = emptyList()
    var triggered = 1
    var last = 0

}