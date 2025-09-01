package com.felipebertelli.movies.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.felipebertelli.movies.navigation.AppRoutes
import com.felipebertelli.movies.ui.components.MoviePoster
import com.felipebertelli.movies.ui.movies.MoviesListScreen

@Preview(showBackground = true)
@Composable
private fun MoviePosterPreview(){
    MoviePoster()
}

@Preview(showBackground = true)
@Composable
private fun MoviesListScreenPreview(){
    MoviesListScreen()
}