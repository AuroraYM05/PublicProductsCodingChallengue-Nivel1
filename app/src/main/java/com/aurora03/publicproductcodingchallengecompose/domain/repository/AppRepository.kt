package com.aurora03.publicproductcodingchallengecompose.domain.repository

import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import kotlinx.coroutines.flow.Flow
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product

interface AppRepository {

     fun getProducts(): Flow<Resource<ProductPage>>

     fun getCategories(): Flow<Resource<PageCategories>>

     fun getProductById(id: String): Flow<Resource<Product>>
}