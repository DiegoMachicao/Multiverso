package com.example.multiverso.data.remote.api

import com.example.multiverso.data.remote.dto.RickAndMortyResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit API Service definition for Rick and Morty API endpoints.
 * Belongs to the Data layer.
 */
interface RickAndMortyApiService {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): RickAndMortyResponseDto
}
