package com.aurora03.publicproductcodingchallengecompose.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class PaginationTest {

    @Test
    fun `given pagination data when create pagination then returns expected values`(){
        //Given
        val expected = Pagination(
            page = 1,
            limit = 10,
            total = 25,
            totalPages = 3
        )
        //When
        val result = Pagination(
            page = 1,
            limit = 10,
            total = 25,
            totalPages = 3
        )
        //Then
        assertEquals(expected, result)
    }

}