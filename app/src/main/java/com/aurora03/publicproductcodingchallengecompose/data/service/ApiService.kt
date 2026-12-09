package com.aurora03.publicproductcodingchallengecompose.data.service

import com.aurora03.publicproductcodingchallengecompose.data.model.ProductDetailResponseDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ProductResponseDTO
import com.aurora03.publicproductcodingchallengecompose.data.model.ResponseCategoriesDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("public/products")
    suspend fun getProducts(
        @Query("page") page: Int,
        @Query("limit") limit: Int,
        @Query("sort") sort: String?,
        @Query("order") order: String?,
        @Query("search") search: String?,
        @Query("status") status: String?,
        @Query("categoryId") categoryId: String?
    ): Response<ProductResponseDTO>

    @GET("products")
    suspend fun getPersonalProducts(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): Response<ProductResponseDTO>

    @GET("public/categories")
    suspend fun getCategories(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): Response<ResponseCategoriesDto>

    @GET("public/products/{id}")
    suspend fun getProductById(@Path("id") id: String): Response<ProductDetailResponseDto>
}