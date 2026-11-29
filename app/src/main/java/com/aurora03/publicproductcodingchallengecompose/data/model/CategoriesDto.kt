package com.aurora03.publicproductcodingchallengecompose.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ResponseCategoriesDto(
    @Json(name = "data") val categories: List<CategoriesDto>,
    @Json(name = "meta") val meta: PaginationDto
)

@JsonClass(generateAdapter = true)
data class CategoriesDto(
    @Json(name = "id") val id: String,
    @Json(name = "spaceId") val spaceId: String,
    @Json(name = "name") val name: String,
    @Json(name = "slug") val slug: String
)
