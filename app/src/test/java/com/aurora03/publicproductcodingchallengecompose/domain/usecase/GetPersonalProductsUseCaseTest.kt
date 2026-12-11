package com.aurora03.publicproductcodingchallengecompose.domain.usecase

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Assert.assertSame
import org.junit.Before
import org.junit.Test

class GetPersonalProductsUseCaseTest {

    private lateinit var repository: AppRepository
    private lateinit var useCase: GetPersonalProductsUseCase

    @Before
    fun setUp(){
        repository = mockk()
        useCase = GetPersonalProductsUseCase(repository)
    }

    @Test
    fun `invoke calls repository getPersonalProducts`(){
        //Given
        val expectedFlow = emptyFlow<Resource<ProductPage>>()

        every {
            repository.getPersonalProducts()
        }returns expectedFlow

        //When
        val result = useCase()

        //Then
        assertSame(expectedFlow, result)
        verify(exactly = 1){
            repository.getPersonalProducts()
        }
    }

    
}