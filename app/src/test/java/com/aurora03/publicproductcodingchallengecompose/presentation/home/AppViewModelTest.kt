package com.aurora03.publicproductcodingchallengecompose.presentation.home

import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories
import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.Pagination
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetCategoriesUseCase
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetPersonalProductsUseCase
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetProductsUseCase
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

class AppViewModelTest {
    //Es para controlar las corrutinas en las pruebas
    private val testDispatcher = StandardTestDispatcher()

    //Casos de uso simulados
    private lateinit var getProductsUseCase: GetProductsUseCase
    private lateinit var getCategoriesUseCase: GetCategoriesUseCase
    private lateinit var getPersonalProductsUseCase: GetPersonalProductsUseCase

    private lateinit var viewModel: AppViewModel


    // Producto de ejemplo para nuestra prueba.
    private val product = Product(
        id = "product-001",
        spaceId = "space-001",
        ownerId = null,
        name = "Laptop",
        description = "Laptop de prueba",
        price = 1500000,
        currency = "MXN",
        stock = 10,
        status = "ACTIVE",
        categoryId = "category-001",
        images = emptyList(),
        version = 1,
        createdAt = "2026-12-11",
        updatedAt = "2026-12-11",
        category = Category(
            id = "category-001",
            name = "Computadoras",
            slug = "computadoras"
        )
    )

    // Página que contiene nuestro producto.
    private val productPage = ProductPage(
        products = listOf(product),
        pagination = Pagination(
            page = 1,
            limit = 5,
            total = 1,
            totalPages = 1
        )
    )

    // Categoría de ejemplo.
    private val category = Categories(
        id = "category-001",
        spaceId = "space-001",
        name = "Computadoras",
        slug = "computadoras"
    )

    // Página que contiene nuestra categoría.
    private val categoriesPage = PageCategories(
        categories = listOf(category),
        pagination = Pagination(
            page = 1,
            limit = 10,
            total = 1,
            totalPages = 1
        )
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)

        // Creamos los mocks.
        getProductsUseCase = mockk()
        getCategoriesUseCase = mockk()
        getPersonalProductsUseCase = mockk()

        // Simulamos la respuesta exitosa de productos.
        every {
            getProductsUseCase(
                page = 1,
                limit = 5,
                search = null,
                status = null,
                categoryId = null,
                sort = null,
                order = null
            )
        } returns flowOf(
            Resource.Success(productPage)
        )

// Simulamos la respuesta exitosa de categorías.
        every {
            getCategoriesUseCase()
        } returns flowOf(
            Resource.Success(categoriesPage)
        )

// Simulamos la respuesta del catálogo personal.
        every {
            getPersonalProductsUseCase(
                page = any(),
                limit = any()
            )
        } returns flowOf(
            Resource.Success(productPage)
        )

        // Creamos el ViewModel con los casos de uso simulados.
        viewModel = AppViewModel(
            getProductsUseCase = getProductsUseCase,
            getCategoriesUseCase = getCategoriesUseCase,
            getPersonalProductsUseCase = getPersonalProductsUseCase
        )
    }

    @Test
    fun `initial load should return products and categories successfully`() = runTest(testDispatcher) {

        // When: dejamos que se ejecuten las corrutinas pendientes.
        advanceUntilIdle()

        // Then: verificamos los productos.
        val productsState = viewModel.uiProductState.value

        // Primero comprobamos si el ViewModel recibió algún error.
        assertFalse(
            "Error recibido: ${productsState.errorMessage}",
            productsState.hasError
        )
        // Después comprobamos los productos.
        assertEquals(listOf(product), productsState.products)
        assertFalse(productsState.isLoading)

        // Then: verificamos las categorías.
        val categoriesState = viewModel.uiCategoriesState.value

        assertEquals(listOf(category), categoriesState.categories)
        assertFalse(categoriesState.isLoading)
        assertFalse(categoriesState.hasError)
    }

    @After
    fun tearDown(){
        // Restauramos el dispatcher principal al terminar cada prueba.
        Dispatchers.resetMain()
    }
}