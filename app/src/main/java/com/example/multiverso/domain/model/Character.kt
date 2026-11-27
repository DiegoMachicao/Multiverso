package com.example.multiverso.domain.model

/**
 * Common domain model representing a character (whether from Pokemon or Rick and Morty).
 * This is the ONLY character model exposed to the presentation layer.
 * Belongs to the Domain layer.
 */
data class Character(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val extraInfo: String? = null
)
