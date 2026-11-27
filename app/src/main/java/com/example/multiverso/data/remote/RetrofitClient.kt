package com.example.multiverso.data.remote

import com.example.multiverso.data.remote.api.PokemonApiService
import com.example.multiverso.data.remote.api.RickAndMortyApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton client providing Retrofit instances for PokéAPI and Rick and Morty API.
 * Belongs to the Data layer.
 */
object RetrofitClient {
    private const val POKEMON_BASE_URL = "https://pokeapi.co/api/v2/"
    private const val RICK_AND_MORTY_BASE_URL = "https://rickandmortyapi.com/api/"

    val pokemonApi: PokemonApiService by lazy {
        Retrofit.Builder()
            .baseUrl(POKEMON_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApiService::class.java)
    }

    val rickAndMortyApi: RickAndMortyApiService by lazy {
        Retrofit.Builder()
            .baseUrl(RICK_AND_MORTY_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RickAndMortyApiService::class.java)
    }
}
