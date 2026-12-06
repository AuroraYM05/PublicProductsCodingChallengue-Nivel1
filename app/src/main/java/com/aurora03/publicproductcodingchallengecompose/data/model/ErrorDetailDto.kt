package com.aurora03.publicproductcodingchallengecompose.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class ApiErrorResponseDto(
    @Json(name = "error") val error: ErrorDetailDto,
    @Json(name = "requestId") val requestId: String
)
@JsonClass(generateAdapter = true)
data class ErrorDetailDto(
    @Json(name = "code") val code: String,
    @Json(name = "message") val message: String,
    @Json(name = "fields") val fields: Map<String, List<String>>? = null
)