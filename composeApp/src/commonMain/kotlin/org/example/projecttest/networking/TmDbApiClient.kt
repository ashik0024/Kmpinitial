package org.example.projecttest.networking

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException
import org.example.projecttest.networking.responseModelClass.CensoredText
import org.example.projecttest.networking.responseModelClass.MoviesResponse
import org.example.projecttest.utils.NetworkError
import org.example.projecttest.utils.Result
import org.example.projecttest.utils.SafeApiCall

class TmDbApiClient(
    private  val httpClient: HttpClient
) {
    private val baseUrl = "https://api.themoviedb.org/3/"
    private val apiKey = "d5e0841ecbb6e7fdff26195934cb6dc7"
    suspend fun discoverMovies(page: Int = 1): Result<MoviesResponse, NetworkError> {
        return SafeApiCall {
            httpClient.get("${baseUrl}discover/movie") {
                parameter("api_key", apiKey)
                parameter("language", "en-US")
                parameter("sort_by", "popularity.desc")
                parameter("page", page)
            }.body<MoviesResponse>()
        }
    }
    
    suspend fun discoverMoviesPaging(page: Int): MoviesResponse {
        return httpClient.get("${baseUrl}discover/movie") {
            parameter("api_key", apiKey)
            parameter("language", "en-US")
            parameter("sort_by", "popularity.desc")
            parameter("page", page)
        }.body()
    }
    
    
}