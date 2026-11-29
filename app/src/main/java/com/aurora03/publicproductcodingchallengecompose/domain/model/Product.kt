package com.aurora03.publicproductcodingchallengecompose.domain.model

data class ProductPage(
    val products: List<Product>,
    val pagination: Pagination
)

data class Product(
    val id: String,
    val spaceId: String,
    val ownerId: String?,
    val name: String,
    val description: String,
    val price: Int,
    val currency: String,
    val stock: Int,
    val status: String,
    val categoryId: String,
    val images: List<String>,
    val version: Int,
    val createdAt: String,
    val updatedAt: String,
    val category: Category
)

data class Category(
    val id: String,
    val name: String,
    val slug: String
)

data class Pagination(
    val page: Int,
    val limit:Int,
    val total: Int,
    val totalPages: Int
)