package com.vishal.android.pl.di

import com.vishal.android.pl.data.remote.MovieDataSource
import com.vishal.android.pl.data.remote.getClient
import com.vishal.android.pl.ui.MovieViewModel
import io.ktor.client.HttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val module = module {
    single<HttpClient> {
        getClient()
    }

    single<MovieDataSource> {
        MovieDataSource(get())
    }

    viewModel {
        MovieViewModel(get())
    }
}