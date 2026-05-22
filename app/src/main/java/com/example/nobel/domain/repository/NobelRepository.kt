package com.example.nobel.domain.repository

import com.example.nobel.domain.model.NobelPrize

interface NobelRepository {
    suspend fun getNobelPrizes(year: String?, category: String?): Result<List<NobelPrize>>
}