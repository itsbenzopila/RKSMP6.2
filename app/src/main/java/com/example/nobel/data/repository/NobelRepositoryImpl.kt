package com.example.nobel.data.repository

import com.example.nobel.data.api.NobelPrizeApi
import com.example.nobel.data.api.ktorClient
import com.example.nobel.data.model.toEntity
import com.example.nobel.domain.model.NobelPrize
import com.example.nobel.domain.repository.NobelRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NobelRepositoryImpl : NobelRepository {
    private val api = NobelPrizeApi(ktorClient)

    override suspend fun getNobelPrizes(year: String?, category: String?): Result<List<NobelPrize>> =
        withContext(Dispatchers.IO) {
            try {
                val response = api.getPrizes(year, category)

                val entities = response.nobelPrizes?.map { it.toEntity() } ?: emptyList()

                Result.success(entities)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}