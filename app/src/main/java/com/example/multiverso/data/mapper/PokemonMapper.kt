package com.example.multiverso.data.mapper

import com.example.multiverso.data.remote.dto.PokemonDetailDto

/**
 * Mapper responsible for converting Pokemon DTOs into the common domain Character model.
 * Belongs to the Data layer.
 */
object PokemonMapper {

    /**
     * Maps [PokemonDetailDto] to domain entity properties once [Character] model is created.
     */
    fun mapToDomainRepresentation(dto: PokemonDetailDto): Triple<Int, String, String?> {
        val id = dto.id ?: 0
        val name = dto.name.orEmpty()
        val imageUrl = dto.sprites?.frontDefault
        return Triple(id, name, imageUrl)
    }
}
