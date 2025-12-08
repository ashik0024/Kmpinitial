package org.example.projecttest.networking.repository

import app.cash.paging.Pager
import org.example.projecttest.networking.TmDbApiClient
import org.example.projecttest.networking.responseModelClass.Movie
import org.example.projecttest.utils.GenericPagingSource


class MoviesRepository(
    private val tmDbApiClient: TmDbApiClient
) {
    suspend fun getPopularMovies(page: Int) = tmDbApiClient.discoverMovies(page=1)
    
    fun getPopularMoviesPager(): Pager<Int, Movie> {
        return Pager(
            config = app.cash.paging.PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                GenericPagingSource(
                    apiCall = { page -> tmDbApiClient.discoverMovies(page) },
                    mapper = { response -> response.results }
                )
            }
        )
    }

}