package com.example.multiverso.data.mapper

import com.example.multiverso.data.remote.dto.RickAndMortyCharacterDto

/**
 * Mapper responsible for converting Rick and Morty Character DTO into a common domain representation.
 * Belongs to the Data layer.
 */
object RickAndMortyMapper {

    /**
     * Maps [RickAndMortyCharacterDto] to common character properties.
     */
    fun mapToCommonRepresentation(dto: RickAndMortyCharacterDto): Triple<Int, String, String?> {
        val id = dto.id ?: 0
        val name = dto.name.orEmpty()
        val imageUrl = dto.image
        return Triple(id, name, imageUrl)
    }
}
