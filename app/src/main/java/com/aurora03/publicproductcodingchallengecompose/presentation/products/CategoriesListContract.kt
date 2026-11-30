package com.aurora03.publicproductcodingchallengecompose.presentation.products

import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories

data class CategoriesListState(
    val categories : List<Categories> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val hasError: Boolean = false
)

sealed interface CategoriesListAction{

    data object LoadCategories: CategoriesListAction

    data object ClearError: CategoriesListAction
}