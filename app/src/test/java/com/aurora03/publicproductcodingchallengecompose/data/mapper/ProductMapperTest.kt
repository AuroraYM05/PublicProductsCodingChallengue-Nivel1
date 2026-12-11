package com.aurora03.publicproductcodingchallengecompose.data.mapper

import com.aurora03.publicproductcodingchallengecompose.data.model.CategoryDTO
import com.aurora03.publicproductcodingchallengecompose.data.model.PaginationDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ProductDto
import com.aurora03.publicproductcodingchallengecompose.data.model.ProductResponseDTO
import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
import com.aurora03.publicproductcodingchallengecompose.domain.model.Pagination
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import org.junit.Assert.assertEquals
import org.junit.Test

class ProductMapperTest {

    private val mapper = ProductMapper()

    @Test
    fun `given ProductDTO when mapToDomain then returns products`(){
        //Given
        val dto = ProductDto(
            id = "product-001",
            spaceId = "space-001",
            ownerId = null,
            name = "Soporte para laptop",
            description = "Soporte ergonomico",
            price = 34900,
            currency = "MXN",
            stock = 10,
            status = "ACTIVE",
            categoryId = "category-001",
            images = emptyList(),
            version = 1,
            createdAt = "2026-12-10T10:00:00Z",
            updatedAt = "2026-12-10T10:00:00Z",
            category = CategoryDTO(
                id = "category-001",
                name = "Accesorios",
                slug = "accesorios"
            )
        )
        //When
        val result = mapper.mapToDomain(dto)

        //Then
        val product = Product(
            id = "product-001",
            spaceId = "space-001",
            ownerId = null,
            name = "Soporte para laptop",
            description = "Soporte ergonomico",
            price = 34900,
            currency = "MXN",
            stock = 10,
            status = "ACTIVE",
            categoryId = "category-001",
            images = emptyList(),
            version = 1,
            createdAt = "2026-12-10T10:00:00Z",
            updatedAt = "2026-12-10T10:00:00Z",
            category = Category(
                id = "category-001",
                name = "Accesorios",
                slug = "accesorios"
            )
        )
        assertEquals(product, result)
    }

    @Test
    fun `given ProductResponseDto when mapToPage the returns ProductPage`(){
        //Given
        val productDto = ProductDto(
            id = "product-001",
            spaceId = "space-001",
            ownerId = null,
            name = "Soporte para laptop",
            description = "Soporte ergonomico",
            price = 34900,
            currency = "MXN",
            stock = 10,
            status = "ACTIVE",
            categoryId = "category-001",
            images = emptyList(),
            version = 1,
            createdAt = "2026-12-10T10:00:00Z",
            updatedAt = "2026-12-10T10:00:00Z",
            category = CategoryDTO(
                id = "category-001",
                name = "Accesorios",
                slug = "accesorios"
            )
        )

        val dto = ProductResponseDTO(
            data = listOf(productDto),
            meta = PaginationDto(
                page = 1,
                limit = 10,
                total = 1,
                totalPages = 1
            )
        )
        //When

        val result = mapper.mapToPage(dto)

        //Then
        val expectedProduct = Product(
            id = "product-001",
            spaceId = "space-001",
            ownerId = null,
            name = "Soporte para laptop",
            description = "Soporte ergonomico",
            price = 34900,
            currency = "MXN",
            stock = 10,
            status = "ACTIVE",
            categoryId = "category-001",
            images = emptyList(),
            version = 1,
            createdAt = "2026-12-10T10:00:00Z",
            updatedAt = "2026-12-10T10:00:00Z",
            category = Category(
                id = "category-001",
                name = "Accesorios",
                slug = "accesorios"
            )
        )

        val expected = ProductPage(
            products = listOf(expectedProduct),
            pagination = Pagination(
                page = 1,
                limit = 10,
                total = 1,
                totalPages = 1
            )
        )

        assertEquals(expected, result)
    }
}