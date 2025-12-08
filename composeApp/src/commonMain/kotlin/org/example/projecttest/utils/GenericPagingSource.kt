package org.example.projecttest.utils

import app.cash.paging.PagingSource
import app.cash.paging.PagingState

/**
 * Generic PagingSource usable for any paginated API.
 *
 * @param T The UI data model (Movie, Episode, Series, etc.)
 * @param RequestType Your API's response type (MoviesResponse, EpisodeResponse, etc.)
 * @param apiCall Function that takes page number → API Result<ResponseType>
 * @param mapper Function that converts ResponseType into List<T>
 */
class GenericPagingSource<T : Any, ResponseType : Any>(
    private val apiCall: suspend (page: Int) -> Result<ResponseType, *>,
    private val mapper: (ResponseType) -> List<T>
) : PagingSource<Int, T>() {
    
    override fun getRefreshKey(state: PagingState<Int, T>): Int? {
        return state.anchorPosition?.let { pos ->
            val page = state.closestPageToPosition(pos)
            page?.prevKey?.plus(1) ?: page?.nextKey?.minus(1)
        }
    }
    
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, T> {
        val page = params.key ?: 1
        
        return try {
            when (val result = apiCall(page)) {
                
                is Result.Success -> {
                    val response = result.data
                    val items = mapper(response)
                    
                    LoadResult.Page(
                        data = items,
                        prevKey = if (page == 1) null else page - 1,
                        nextKey = if (items.isEmpty()) null else page + 1
                    )
                }
                
                is Result.Error -> {
                    LoadResult.Error(Exception(result.error.toString()))
                }
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}



