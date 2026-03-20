package com.echo.circle.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echo.circle.data.model.Song
import com.echo.circle.data.model.User
import com.echo.circle.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MusicViewModel(private val repository: MusicRepository) : ViewModel() {
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _songs = MutableStateFlow<List<Song>>(emptyList())
    val songs: StateFlow<List<Song>> = _songs

    private val _recommendations = MutableStateFlow<List<Song>>(emptyList())
    val recommendations: StateFlow<List<Song>> = _recommendations

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(email: String) {
        // Mock login for demo/testing responsiveness
        _currentUser.value = User(
            id = 1,
            name = email.split("@")[0].capitalize(),
            email = email,
            tagline = "Music is life",
            tasteDNA = mapOf("Pop" to 8, "Rock" to 5, "Jazz" to 3)
        )
    }

    fun loadSongs() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _songs.value = repository.getSongs()
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun likeSong(songId: Int) {
        val user = _currentUser.value ?: return
        viewModelScope.launch {
            try {
                repository.likeSong(user.id, songId)
                // Refresh recommendations after liking
                loadRecommendations()
            } catch (e: Exception) { }
        }
    }

    fun loadRecommendations() {
        val user = _currentUser.value ?: return
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _recommendations.value = repository.getRecommendations(user.id)
            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }
}
