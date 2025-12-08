package org.example.projecttest.Screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.paging.LoadState
import app.cash.paging.compose.collectAsLazyPagingItems
import org.example.projecttest.networking.responseModelClass.MoviesResponse
import org.example.projecttest.utils.NetworkError
import org.example.projecttest.viewmodels.MoviesViewModel
import org.example.projecttest.utils.Result

@Composable
fun MoviesScreen(viewModel: MoviesViewModel) {
    val moviesResult by viewModel.moviesState.collectAsState()
    val movies = viewModel.moviesFlow.collectAsLazyPagingItems()
    
//    LaunchedEffect(Unit) {
//        viewModel.loadMovies(1)
//    }
//
//    when (val result = moviesResult) {
//        is Result.Success -> {
//            val movies = result.data.results
//            LazyColumn {
//                items(movies) { movie ->
//                    Text(movie.title)
//                }
//            }
//        }
//        is Result.Error -> {
//            Text("Error: ${result.error}")
//        }
//        null -> {
//            CircularProgressIndicator()
//        }
//    }
    LazyColumn {
        items(movies.itemCount) { index ->
            val movie = movies[index]
            movie?.let {
                Text(text = index.toString()+": "+it.title)
            }
        }
        
        // Handle pagination loading & errors
        movies.apply {
            when (val state = loadState.refresh) {
                is LoadState.Loading -> {
                    item {
                        CircularProgressIndicator()
                    }
                }
                
                is LoadState.Error -> {
                    item {
                        Text("Error: ${state.error.toString()}")
                    }
                }
                else -> {}
            }
            
            when (val state = loadState.append) {
                is LoadState.Loading -> {
                    item {
                        CircularProgressIndicator()
                    }
                }
                else -> {}
            }
        }
    }
}
