package com.example.multiverso.domain.repository

import com.example.multiverso.domain.model.SampleModel

/**
 * Repository interface defining data contracts for the domain layer.
 * Belongs to the Domain layer.
 */
interface SampleRepository {
    suspend fun getSampleData(): SampleModel
}
