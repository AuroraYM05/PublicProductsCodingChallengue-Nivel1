package com.aurora03.publicproductcodingchallengecompose.domain.repository

import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import kotlinx.coroutines.flow.Flow
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product

interface AppRepository {

     fun getProducts(
          page: Int = 1,
          limit: Int = 10,
          search: String? = null,
          status: String? = null,
          categoryId: String? = null,
          sort: String? = null,
          order: String? = null
     ): Flow<Resource<ProductPage>>

     fun getPersonalProducts(
          page: Int = 1,
          limit: Int = 10
     ):Flow<Resource<ProductPage>>

     fun getCategories(): Flow<Resource<PageCategories>>

     fun getProductById(id: String): Flow<Resource<Product>>
}