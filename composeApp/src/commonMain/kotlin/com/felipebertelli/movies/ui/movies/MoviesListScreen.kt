package com.felipebertelli.movies.ui.movies

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults.contentPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.felipebertelli.movies.ui.components.MoviePoster

@Composable
fun MoviesListRoute() {
    MoviesListScreen()
}

@Composable
fun MoviesListScreen() {
    Scaffold { paddingValues ->
        LazyColumn (
            modifier = Modifier
                .padding(PaddingValues()),
            contentPadding = PaddingValues(vertical = 16.dp)
        ){
            item {
                Column {
                    Text(
                        modifier = Modifier
                            .padding(16.dp),
                        text = "Movies List Screen",
                        style = MaterialTheme.typography.titleLarge
                    )
                    LazyRow(
                        modifier = Modifier
                        .padding(top = 8.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ){
                        items(10){
                            MoviePoster()
                        }
                    }
                }

            }
        }

    }

}