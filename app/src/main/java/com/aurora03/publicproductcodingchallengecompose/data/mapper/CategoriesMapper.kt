package com.aurora03.publicproductcodingchallengecompose.data.mapper

import com.aurora03.publicproductcodingchallengecompose.data.model.CategoriesDto
import com.aurora03.publicproductcodingchallengecompose.data.model.PaginationDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ResponseCategoriesDto
import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.Pagination
import javax.inject.Inject

class CategoriesMapper @Inject constructor(){
    fun mapToDomain(dto: CategoriesDto): Categories{
        return Categories(
            id = dto.id,
            spaceId = dto.spaceId,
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

    fun mapToPage(dto: ResponseCategoriesDto): PageCategories{
        return PageCategories(
            categories = dto.categories.map { categoriesDto ->
                mapToDomain(categoriesDto)
            },
            pagination = mapToDomainPagination(dto.meta)
        )
    }


}