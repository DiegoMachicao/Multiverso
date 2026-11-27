package com.example.multiverso.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTOs representing the JSON responses from Rick and Morty API.
 * Belongs to the Data layer.
 */

data class RickAndMortyResponseDto(
    @SerializedName("info") val info: RickAndMortyInfoDto?,
    @SerializedName("results") val results: List<RickAndMortyCharacterDto>?
)

data class RickAndMortyInfoDto(
    @SerializedName("count") val count: Int?,
    @SerializedName("pages") val pages: Int?,
    @SerializedName("next") val next: String?,
    @SerializedName("prev") val prev: String?
)

data class RickAndMortyCharacterDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val name: String?,
    @SerializedName("status") val status: String?,
    @SerializedName("species") val species: String?,
    @SerializedName("type") val type: String?,
    @SerializedName("gender") val gender: String?,
    @SerializedName("origin") val origin: RickAndMortyOriginDto?,
    @SerializedName("location") val location: RickAndMortyLocationDto?,
    @SerializedName("image") val image: String?,
    @SerializedName("episode") val episode: List<String>?,
    @SerializedName("url") val url: String?,
    @SerializedName("created") val created: String?
)

data class RickAndMortyOriginDto(
    @SerializedName("name") val name: String?,
    @SerializedName("url") val url: String?
)

data class RickAndMortyLocationDto(
    @SerializedName("name") val name: String?,
    @SerializedName("url") val url: String?
)
