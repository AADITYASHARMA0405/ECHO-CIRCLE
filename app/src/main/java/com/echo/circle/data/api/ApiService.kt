package com.echo.circle.data.api

import com.echo.circle.data.model.*
import retrofit2.http.*

interface ApiService {
    @POST("auth/signup")
    suspend fun signup(@Body body: Map<String, String>): AuthResponse

    @POST("auth/login")
    suspend fun login(@Body body: Map<String, String>): AuthResponse

    @GET("songs")
    suspend fun getSongs(): List<Song>

    @GET("songs/search")
    suspend fun searchSongs(@Query("q") query: String): List<Song>

    @GET("songs/filter")
    suspend fun filterSongs(@Query("mood") mood: String): List<Song>

    @POST("songs/like/{id}")
    suspend fun likeSong(@Path("id") songId: Int, @Body body: Map<String, Int>): Map<String, Any>

    @POST("recommendations/for-you")
    suspend fun getRecommendations(@Body body: Map<String, Int>): List<Song>

    @GET("recommendations/taste-dna")
    suspend fun getTasteDNA(@Query("userId") userId: Int): TasteDNAResponse
}
