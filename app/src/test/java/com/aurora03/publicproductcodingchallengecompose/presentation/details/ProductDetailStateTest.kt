package com.aurora03.publicproductcodingchallengecompose.presentation.details

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class ProductDetailStateTest {
    @Test
    fun `ProductDetailState has default values`() {
        // Given: creamos el estado sin proporcionar valores.
        val state = ProductDetailState()

        // Then: verificamos sus valores iniciales.
        assertNull(state.product)
        assertFalse(state.isLoading)
        assertNull(state.errorMessage)
        assertFalse(state.hasError)
    }

    @Test
    fun `LoadProduct contains product id`() {
        // Given: identificador del producto.
        val productId = "product-001"

        // When: creamos la acción para cargarlo.
        val action = ProductDetailAction.LoadProduct(productId)

        // Then: verificamos que conserve el identificador.
        assertEquals(productId, action.productId)
    }

    @Test
    fun `NavigateBack is the expected action`() {
        // When: obtenemos la acción de navegación.
        val action = ProductDetailAction.NavigateBack

        // Then: verificamos que sea la acción esperada.
        assertSame(ProductDetailAction.NavigateBack, action)
    }

    @Test
    fun `ClearError is the expected action`() {
        // When: obtenemos la acción para limpiar el error.
        val action = ProductDetailAction.ClearError

        // Then: verificamos que sea la acción esperada.
        assertSame(ProductDetailAction.ClearError, action)
    }

}