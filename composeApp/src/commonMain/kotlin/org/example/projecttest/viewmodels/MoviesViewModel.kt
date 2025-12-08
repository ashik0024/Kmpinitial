package org.example.projecttest.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.cash.paging.cachedIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.example.projecttest.networking.repository.MoviesRepository
import org.example.projecttest.networking.responseModelClass.MoviesResponse
import org.example.projecttest.utils.NetworkError
import org.example.projecttest.utils.Result

class MoviesViewModel(
    private val repository: MoviesRepository,
    private val scope: CoroutineScope = CoroutineScope(Dispatchers.Main)
) : ViewModel(){
    private val _moviesState = MutableStateFlow<Result<MoviesResponse, NetworkError>?>(null)
    val moviesState: StateFlow<Result<MoviesResponse, NetworkError>?> = _moviesState
    
    fun loadMovies(page: Int = 1) {
        scope.launch {
            val result = repository.getPopularMovies(page)
            _moviesState.value = result
        }
    }
    
    val moviesFlow = repository
        .getPopularMoviesPager()
        .flow
        .cachedIn(viewModelScope)
}
