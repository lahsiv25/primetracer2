package com.vishal.android.pl.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.takeFrom
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun getClient(): HttpClient{

    val json = Json{
        isLenient = true
        prettyPrint = true
        coerceInputValues = true
        ignoreUnknownKeys = true
        explicitNulls = false

    }
    return HttpClient(Android){
        install(ContentNegotiation){
            json(json)
            engine {
                connectTimeout = 30_000
            }
        }
        install(DefaultRequest){
            url {
                takeFrom("https://api.themoviedb.org/3/movie/popular?api_key=13befb0c6409e8c61c5e9ec4265a1d1c")
                protocol = URLProtocol.HTTPS
            }
            contentType(ContentType.Application.Json)
        }
    }
}
