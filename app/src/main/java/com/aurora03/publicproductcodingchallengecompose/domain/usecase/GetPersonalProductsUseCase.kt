package com.aurora03.publicproductcodingchallengecompose.domain.usecase

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPersonalProductsUseCase @Inject constructor(
    private val repository: AppRepository
) {
    operator fun invoke(
        page: Int = 1,
        limit: Int = 10
    ): Flow<Resource<ProductPage>> = repository.getPersonalProducts(
        page = page,
        limit = limit
    )
}