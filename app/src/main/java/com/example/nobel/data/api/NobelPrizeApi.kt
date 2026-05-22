package com.example.nobel.data.api

import com.example.nobel.data.dto.NobelPrizeResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class NobelPrizeApi(private val client: HttpClient) {

    suspend fun getPrizes(year: String?, category: String?): NobelPrizeResponseDto {
        return client.get("https://api.nobelprize.org/2.1/nobelPrizes") {
            parameter("limit", "25")
            parameter("offset", "0")

            // Добавляем параметры только если они переданы
            if (year != null) {
                parameter("nobelPrizeYear", year)
            }
            if (category != null) {
                parameter("nobelPrizeCategory", category)
            }
        }.body()
    }
}