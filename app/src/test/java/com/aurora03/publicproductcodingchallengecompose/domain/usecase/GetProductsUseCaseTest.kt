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

class GetProductsUseCaseTest {

    private lateinit var repository: AppRepository
    private lateinit var useCase: GetProductsUseCase

    @Before
    fun setUp(){
        repository = mockk()
        useCase = GetProductsUseCase(repository)
    }

    @Test
    fun `invoke calls repository getProducts`(){
        //Given
        val expectedFlow = emptyFlow<Resource<ProductPage>>()

        every {
            repository.getProducts()
        }returns expectedFlow

        //When
        val result = useCase()

        //Then
        assertSame(expectedFlow, result)
        verify(exactly = 1){
            repository.getProducts()
        }
    }

    @Test
    fun `invoke passes filters to repository`() {

        // GIVEN
        val expectedFlow = emptyFlow<Resource<ProductPage>>()

        every {
            repository.getProducts(
                page = 2,
                limit = 5,
                search = null,
                status = null,
                categoryId = null,
                sort = null,
                order = null
            )
        } returns expectedFlow

        // WHEN
        val result = useCase(
            page = 2,
            limit = 5
        )

        // THEN
        assertSame(expectedFlow, result)

        verify(exactly = 1) {
            repository.getProducts(
                page = 2,
                limit = 5,
                search = null,
                status = null,
                categoryId = null,
                sort = null,
                order = null
            )
        }
    }


    @Test
    fun `invoke passes search without other filters`() {

        // GIVEN: configuramos una búsqueda sin otros filtros.
        val expectedFlow = emptyFlow<Resource<ProductPage>>()

        every {
            repository.getProducts(
                page = 1,
                limit = 10,
                search = "laptop",
                status = null,
                categoryId = null,
                sort = null,
                order = null
            )
        } returns expectedFlow

        // WHEN: ejecutamos el caso de uso.
        val result = useCase(search = "laptop")

        // THEN: comprobamos que devuelve el Flow esperado.
        assertSame(expectedFlow, result)

        // Verificamos que envió la búsqueda y conservó
        // los demás parámetros con sus valores predeterminados.
        verify(exactly = 1) {
            repository.getProducts(
                page = 1,
                limit = 10,
                search = "laptop",
                status = null,
                categoryId = null,
                sort = null,
                order = null
            )
        }
    }
}