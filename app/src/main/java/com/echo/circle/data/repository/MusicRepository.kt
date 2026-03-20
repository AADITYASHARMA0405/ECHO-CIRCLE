package com.echo.circle.data.repository

import com.echo.circle.data.api.ApiService
import com.echo.circle.data.model.*

class MusicRepository(private val apiService: ApiService) {
    suspend fun login(email: String, password: String) = apiService.login(mapOf("email" to email, "password" to password))
    suspend fun signup(name: String, email: String, password: String) = apiService.signup(mapOf("name" to name, "email" to email, "password" to password))
    
    suspend fun getSongs() = apiService.getSongs()
    suspend fun searchSongs(query: String) = apiService.searchSongs(query)
    suspend fun filterSongs(mood: String) = apiService.filterSongs(mood)
    
    suspend fun likeSong(userId: Int, songId: Int) = apiService.likeSong(songId, mapOf("userId" to userId))
    suspend fun getRecommendations(userId: Int) = apiService.getRecommendations(mapOf("userId" to userId))
    suspend fun getTasteDNA(userId: Int) = apiService.getTasteDNA(userId)
}
