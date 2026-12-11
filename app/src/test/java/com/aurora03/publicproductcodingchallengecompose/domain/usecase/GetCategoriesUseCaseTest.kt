package com.aurora03.publicproductcodingchallengecompose.domain.usecase

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test

class GetCategoriesUseCaseTest {

    private lateinit var repository: AppRepository
    private lateinit var useCase: GetCategoriesUseCase

    @Before
    fun setUp(){
        //Given
        repository = mockk()
        useCase = GetCategoriesUseCase(repository)

    }

    @Test
    fun `invoke calls repository getCategories`(){
        //Given
        val expectedFlow = emptyFlow<Resource<PageCategories>>()

        every {
            repository.getCategories()
        }returns expectedFlow

        //When
        val result = useCase()

        //Then
        assertSame(expectedFlow, result)

        verify(exactly = 1){
            repository.getCategories()
        }
    }
}