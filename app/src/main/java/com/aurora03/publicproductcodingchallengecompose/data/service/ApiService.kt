package com.aurora03.publicproductcodingchallengecompose.data.service

import com.aurora03.publicproductcodingchallengecompose.data.model.ProductResponseDTO
import com.aurora03.publicproductcodingchallengecompose.data.model.ResponseCategoriesDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("public/products")
    suspend fun getProducts(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): Response<ProductResponseDTO>

    @GET("public/categories")
    suspend fun getCategories(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): Response<ResponseCategoriesDto>
}