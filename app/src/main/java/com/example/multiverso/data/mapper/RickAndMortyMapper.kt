package com.example.multiverso.data.mapper

import com.example.multiverso.data.remote.dto.RickAndMortyCharacterDto
import com.example.multiverso.domain.model.Character

/**
 * Mapper responsible for converting Rick and Morty Character DTO into the domain [Character] model.
 * Belongs to the Data layer.
 */
object RickAndMortyMapper {

    /**
     * Maps [RickAndMortyCharacterDto] to domain [Character] model.
     */
    fun mapToCharacter(dto: RickAndMortyCharacterDto): Character {
        val id = dto.id ?: 0
        val name = dto.name.orEmpty()
        val imageUrl = dto.image
        val species = dto.species ?: "Unknown"
        val status = dto.status ?: "Unknown"
        return Character(
            id = id,
            name = name,
            imageUrl = imageUrl,
            extraInfo = "$species - $status"
        )
    }
}
