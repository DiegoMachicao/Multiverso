package com.example.multiverso.data.repository

import com.example.multiverso.data.mapper.PokemonMapper
import com.example.multiverso.data.mapper.RickAndMortyMapper
import com.example.multiverso.data.remote.api.PokemonApiService
import com.example.multiverso.data.remote.api.RickAndMortyApiService
import com.example.multiverso.domain.model.Character
import com.example.multiverso.domain.repository.CharacterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Implementation of [CharacterRepository] that coordinates data fetching from [PokemonApiService]
 * and [RickAndMortyApiService], maps responses to domain [Character] models, and manages error safety.
 * Belongs to the Data layer.
 */
class CharacterRepositoryImpl(
    private val pokemonApiService: PokemonApiService,
    private val rickAndMortyApiService: RickAndMortyApiService
) : CharacterRepository {

    override suspend fun getPokemonCharacters(limit: Int, offset: Int): Result<List<Character>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = pokemonApiService.getPokemonList(limit = limit, offset = offset)
                val results = response.results.orEmpty()
                val characters = results.map { PokemonMapper.mapItemToCharacter(it) }
                Result.success(characters)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun getRickAndMortyCharacters(page: Int): Result<List<Character>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = rickAndMortyApiService.getCharacters(page = page)
                val results = response.results.orEmpty()
                val characters = results.map { RickAndMortyMapper.mapToCharacter(it) }
                Result.success(characters)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
