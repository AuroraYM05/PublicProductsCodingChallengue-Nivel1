package com.aurora03.publicproductcodingchallengecompose.presentation.home

import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import retrofit2.http.Query

data class ProductListState(
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val errorMessage: String? = null,
    val hasError: Boolean = false
)

sealed interface ProductListAction {

    data object LoadProducts : ProductListAction

    data object LoadMoreProducts: ProductListAction

    data class OnProductClicked(val productId : String): ProductListAction

    data object ClearError: ProductListAction

    data class onScrollNearEnd(val lastVisibleItemIndex: Int, val totalItemsCount:Int
    ): ProductListAction

    data class SearchProducts(val query: String) : ProductListAction
}