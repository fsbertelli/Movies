package com.felipebertelli.movies.domain.model

data class Movie(
    val id : Int,
    val tittle : String,
    val overview : String,
    val posterUrl : String
)

//FAKE OBJECT

val movie1 = Movie(
    id = 1,
    tittle = "Movie 1",
    overview = "Overview 1",
    posterUrl = "https://m.media-amazon.com/images/M/MV5BM2MyNjYxNmYtYTAwNi00MTYxLWJmNWYtYzZlODY3ZTk3OTFlXkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_FMjpg_UX1000_.jpg")