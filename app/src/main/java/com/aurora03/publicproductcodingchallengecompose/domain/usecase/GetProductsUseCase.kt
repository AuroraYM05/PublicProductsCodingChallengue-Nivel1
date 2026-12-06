package com.aurora03.publicproductcodingchallengecompose.domain.usecase

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: AppRepository
) {
    operator fun invoke(
    page: Int = 1,
    limit: Int = 10,
    search: String? = null,
    status: String? = null,
    categoryId: String? = null,
    sort: String? = null,
    order: String? = null
    ): Flow<Resource<ProductPage>> = repository.getProducts(
        page = page,
        limit = limit,
        search = search,
        status = status,
        categoryId = categoryId,
        sort = sort,
        order = order
    )
}