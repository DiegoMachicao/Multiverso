package com.example.multiverso.domain.repository

import com.example.multiverso.domain.model.Character

/**
 * Repository interface defining methods to fetch characters from different data sources.
 * Belongs to the Domain layer.
 */
interface CharacterRepository {
    suspend fun getPokemonCharacters(limit: Int = 20, offset: Int = 0): Result<List<Character>>
    suspend fun getRickAndMortyCharacters(page: Int = 1): Result<List<Character>>
}
