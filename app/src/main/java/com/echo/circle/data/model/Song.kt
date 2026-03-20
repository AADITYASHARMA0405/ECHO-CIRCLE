package com.echo.circle.data.model

data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val genres: List<String>,
    val mood: String,
    val tempo: String
)
