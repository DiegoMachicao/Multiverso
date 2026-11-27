package com.example.multiverso.data.mapper

import com.example.multiverso.data.remote.dto.SampleDto
import com.example.multiverso.domain.model.SampleModel

/**
 * Mapper responsible for converting Data Transfer Objects (DTOs) or Entities into Domain Models.
 * Belongs to the Data layer.
 */
object SampleMapper {
    fun mapToDomain(dto: SampleDto): SampleModel {
        return SampleModel(
            id = dto.id.orEmpty(),
            name = dto.name.orEmpty()
        )
    }
}
