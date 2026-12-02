package com.aurora03.publicproductcodingchallengecompose.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    data object ProductList: Screen()

    @Serializable
    data class ProductDetail(val productId: String) : Screen()
}