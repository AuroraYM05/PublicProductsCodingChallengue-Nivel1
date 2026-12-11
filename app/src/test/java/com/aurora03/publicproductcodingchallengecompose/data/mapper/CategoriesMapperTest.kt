package com.aurora03.publicproductcodingchallengecompose.data.mapper

import com.aurora03.publicproductcodingchallengecompose.data.model.CategoriesDto
import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories
import org.junit.Assert.assertEquals
import org.junit.Test

class CategoriesMapperTest {

    private val mapper = CategoriesMapper()

    @Test
    fun `given CategoriesDto when mapToDomain then returns categories`(){
        val dto = CategoriesDto(
            id = "category-001",
            spaceId = "space-001",
            name = "Accesorios",
            slug = "accesorios"
        )

        val result = mapper.mapToDomain(dto)

        val category = Categories(
            id = "category-001",
            spaceId = "space-001",
            name = "Accesorios",
            slug = "accesorios"
        )

        assertEquals(category, result)
    }

}