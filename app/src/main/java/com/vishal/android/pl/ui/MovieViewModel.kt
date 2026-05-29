package com.vishal.android.pl.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vishal.android.pl.Movie
import com.vishal.android.pl.data.local
import com.vishal.android.pl.data.remote.MovieDataSource
import com.vishal.android.pl.util.vlog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MovieViewModel(val movieDataSource: MovieDataSource): ViewModel() {

    val moviesLiveData = MutableLiveData<List<com.vishal.android.pl.data.model.Movie>>()

    fun getMovies(page:Int){
        viewModelScope.launch(Dispatchers.IO) {
            val movies = movieDataSource.getMovies(page)
            movies.vlog()
            val final = mutableListOf<com.vishal.android.pl.data.model.Movie>()
            final.addAll(local.latestMovies)
            final.addAll(movies.results)
            moviesLiveData.postValue(final.distinctBy { it.id })
            local.triggered = movies.page
            local.latestMovies = final.distinctBy { it.id }
        }
    }

}