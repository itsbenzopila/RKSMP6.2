package com.example.nobel.domain.model

data class NobelPrize(
    val id: String,
    val year: String,
    val category: String,
    val laureates: List<Laureate>
)

data class Laureate(
    val id: String,
    val fullName: String,
    val motivation: String,
    val country: String,
    val portraitUrl: String?
)