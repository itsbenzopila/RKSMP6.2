package com.example.nobel.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class NobelPrizeResponseDto(
    val nobelPrizes: List<NobelPrizeDto>? = null
)

@Serializable
data class NobelPrizeDto(
    val awardYear: String? = null,
    val category: CategoryDto? = null,
    val laureates: List<LaureateDto>? = null
)

@Serializable
data class CategoryDto(
    val en: String? = null
)

@Serializable
data class LaureateDto(
    val id: String? = null,
    val fullName: NameWrapperDto? = null,
    val motivation: MotivationDto? = null,
    val birth: BirthDto? = null,
    val links: List<LinkDto>? = null
)

@Serializable
data class NameWrapperDto(
    val en: String? = null
)

@Serializable
data class MotivationDto(
    val en: String? = null
)

@Serializable
data class BirthDto(
    val place: PlaceDto? = null
)

@Serializable
data class PlaceDto(
    val country: CountryWrapperDto? = null
)

@Serializable
data class CountryWrapperDto(
    val en: String? = null
)

@Serializable
data class LinkDto(
    val rel: String? = null,
    val href: String? = null
)