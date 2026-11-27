package com.example.multiverso.data.mapper

import com.example.multiverso.data.remote.dto.PokemonDetailDto
import com.example.multiverso.data.remote.dto.PokemonItemDto
import com.example.multiverso.domain.model.Character

/**
 * Mapper responsible for converting Pokemon DTOs into the domain [Character] model.
 * Belongs to the Data layer.
 */
object PokemonMapper {

    /**
     * Maps [PokemonItemDto] to domain [Character] model.
     */
    fun mapItemToCharacter(dto: PokemonItemDto): Character {
        val id = extractIdFromUrl(dto.url)
        val name = dto.name.orEmpty().replaceFirstChar { it.uppercase() }
        val imageUrl = if (id > 0) {
            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
        } else {
            null
        }
        return Character(
            id = id,
            name = name,
            imageUrl = imageUrl,
            extraInfo = "Pokémon"
        )
    }

    /**
     * Maps [PokemonDetailDto] to domain [Character] model.
     */
    fun mapDetailToCharacter(dto: PokemonDetailDto): Character {
        val id = dto.id ?: 0
        val name = dto.name.orEmpty().replaceFirstChar { it.uppercase() }
        val imageUrl = dto.sprites?.frontDefault
        val types = dto.types?.mapNotNull { it.type?.name }?.joinToString(", ") ?: "Unknown"
        return Character(
            id = id,
            name = name,
            imageUrl = imageUrl,
            extraInfo = "Types: $types"
        )
    }

    private fun extractIdFromUrl(url: String?): Int {
        if (url.isNullOrBlank()) return 0
        return url.trimEnd('/').split('/').last().toIntOrNull() ?: 0
    }
}
