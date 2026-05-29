package com.vishal.android.pl.data.remote

import com.vishal.android.pl.data.model.MovieData
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class MovieDataSource(private val apiClient: HttpClient) {

    suspend fun getMovies(page:Int): MovieData {
        return apiClient.get {
            url {
                parameters.append("page", page.toString())
            }
        }.body<MovieData>()
    }

}