package com.felipebertelli.movies.navigation

import kotlinx.serialization.Serializable

interface AppRoutes {

    @Serializable
    data object MovieList : AppRoutes
    @Serializable
    data class MovieDetails(val id: Int) : AppRoutes
}