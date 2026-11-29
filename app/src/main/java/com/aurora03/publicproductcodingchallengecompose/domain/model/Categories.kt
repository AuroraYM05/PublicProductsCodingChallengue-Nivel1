package com.aurora03.publicproductcodingchallengecompose.domain.model


data class PageCategories(
    val categories : List<Categories>,
    val pagination: Pagination
)

data class Categories(
    val id: String,
    val spaceId: String,
    val name: String,
    val slug: String
)