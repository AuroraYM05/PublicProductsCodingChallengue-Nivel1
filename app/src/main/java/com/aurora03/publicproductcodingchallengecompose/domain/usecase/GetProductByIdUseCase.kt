package com.aurora03.publicproductcodingchallengecompose.domain.usecase

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: AppRepository
){
    suspend operator fun invoke(id: String): Flow<Resource<Product>> = repository.getProductById(id)
}