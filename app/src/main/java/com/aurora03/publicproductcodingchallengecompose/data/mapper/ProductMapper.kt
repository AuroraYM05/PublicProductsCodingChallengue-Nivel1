package com.aurora03.publicproductcodingchallengecompose.data.mapper

import com.aurora03.publicproductcodingchallengecompose.data.model.CategoryDTO
import com.aurora03.publicproductcodingchallengecompose.data.model.PaginationDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ProductDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ProductResponseDTO
import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
import com.aurora03.publicproductcodingchallengecompose.domain.model.Pagination
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import javax.inject.Inject

class ProductMapper @Inject constructor(){
    fun mapToDomain(dto: ProductDto): Product{
        return Product(
            id = dto.id,
            spaceId = dto.spaceId,
            ownerId = dto.ownerId,
            name = dto.name,
            description = dto.description,
            price = dto.price,
            currency = dto.currency,
            stock = dto.stock,
            status = dto.status,
            categoryId = dto.categoryId,
            images = dto.images,
            version = dto.version,
            createdAt = dto.createdAt,
            updatedAt = dto.updatedAt,
            category = mapToDomainCategory(dto.category)
        )
    }

    private fun mapToDomainCategory(dto: CategoryDTO): Category{
        return Category(
            id = dto.id,
            name = dto.name,
            slug = dto.slug
        )
    }

    fun mapToDomainPagination(dto: PaginationDto): Pagination {
        return Pagination(
            page = dto.page,
            limit = dto.limit,
            total = dto.total,
            totalPages = dto.totalPages
        )
    }

    fun mapToPage(dto: ProductResponseDTO): ProductPage {
        return ProductPage(
            products = dto.data.map { productDto ->
                mapToDomain(productDto)
            },
            pagination = mapToDomainPagination(dto.meta))
    }
}
