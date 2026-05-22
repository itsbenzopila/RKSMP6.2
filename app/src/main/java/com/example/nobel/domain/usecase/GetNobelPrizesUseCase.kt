package com.example.nobel.domain.usecase

import com.example.nobel.domain.model.NobelPrize
import com.example.nobel.domain.repository.NobelRepository

class GetNobelPrizesUseCase(private val repository: NobelRepository) {

    private val categoryMap = mapOf(
        "physics" to "phy",
        "chemistry" to "che",
        "literature" to "lit",
        "peace" to "pea",
        "medicine" to "med",
        "economics" to "eco"
    )

    suspend operator fun invoke(year: String?, category: String?): Result<List<NobelPrize>> {
        val cleanYear = year?.trim()?.takeIf { it.isNotEmpty() }

        val cleanCategory = category?.lowercase()?.let {
            if (it == "all") null else categoryMap[it] ?: it
        }

        return repository.getNobelPrizes(cleanYear, cleanCategory)
    }
}