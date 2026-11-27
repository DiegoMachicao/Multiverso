package com.example.multiverso.data.repository

import com.example.multiverso.data.remote.api.ApiService
import com.example.multiverso.domain.model.SampleModel
import com.example.multiverso.domain.repository.SampleRepository

/**
 * Concrete implementation of [SampleRepository]. Coordinates data sources (API, local DB, etc.)
 * and maps data to domain models.
 * Belongs to the Data layer.
 */
class SampleRepositoryImpl(
    private val apiService: ApiService
) : SampleRepository {
    override suspend fun getSampleData(): SampleModel {
        // TODO: Implement actual data fetching and mapping
        return SampleModel(id = "1", name = "Multiverso Academic Project")
    }
}
