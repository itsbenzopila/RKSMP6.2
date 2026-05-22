package com.example.nobel.data.model

import com.example.nobel.data.dto.NobelPrizeDto
import com.example.nobel.domain.model.Laureate
import com.example.nobel.domain.model.NobelPrize

fun NobelPrizeDto.toEntity(): NobelPrize {
    val yearStr = this.awardYear ?: "Unknown"
    val catStr = this.category?.en ?: "Unknown"

    val laureateEntities = this.laureates?.map { dto ->
        val portrait = dto.links?.find { it.rel == "laureate-portrait" }?.href
        Laureate(
            id = dto.id ?: java.util.UUID.randomUUID().toString(),
            fullName = dto.fullName?.en ?: "Unknown Name",
            motivation = dto.motivation?.en ?: "No motivation provided...",
            country = dto.birth?.place?.country?.en ?: "Unknown Country",
            portraitUrl = portrait
        )
    } ?: emptyList()

    return NobelPrize(
        id = "${yearStr}_${catStr}",
        year = yearStr,
        category = catStr,
        laureates = laureateEntities
    )
}