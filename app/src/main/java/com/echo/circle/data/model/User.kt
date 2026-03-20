package com.echo.circle.data.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val likedSongs: List<Int> = emptyList(),
    val tasteDNA: Map<String, Int> = emptyMap(),
    val tagline: String? = null
)

data class AuthResponse(
    val token: String,
    val user: User
)

data class TasteDNAResponse(
    val dna: Map<String, Int>,
    val tagline: String
)
