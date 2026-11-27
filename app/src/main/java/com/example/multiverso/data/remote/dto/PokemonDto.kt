package com.example.multiverso.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTOs representing the JSON responses from PokéAPI.
 * Belongs to the Data layer.
 */

data class PokemonListResponseDto(
    @SerializedName("count") val count: Int?,
    @SerializedName("next") val next: String?,
    @SerializedName("previous") val previous: String?,
    @SerializedName("results") val results: List<PokemonItemDto>?
)

data class PokemonItemDto(
    @SerializedName("name") val name: String?,
    @SerializedName("url") val url: String?
)

data class PokemonDetailDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("height") val height: Int?,
    @SerializedName("weight") val weight: Int?,
    @SerializedName("sprites") val sprites: PokemonSpritesDto?,
    @SerializedName("types") val types: List<PokemonTypeSlotDto>?
)

data class PokemonSpritesDto(
    @SerializedName("front_default") val frontDefault: String?
)

data class PokemonTypeSlotDto(
    @SerializedName("slot") val slot: Int?,
    @SerializedName("type") val type: PokemonTypeDto?
)

data class PokemonTypeDto(
    @SerializedName("name") val name: String?,
    @SerializedName("url") val url: String?
)
