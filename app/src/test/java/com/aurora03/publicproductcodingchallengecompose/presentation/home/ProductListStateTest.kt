package com.aurora03.publicproductcodingchallengecompose.presentation.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductListStateTest {

    @Test
    fun `ProductListState has default values`(){
        //Given
        val state = ProductListState()

        //Then
        assertTrue(state.products.isEmpty())
        assertFalse(state.isLoading)
        assertFalse(state.isLoadingMore)
        assertNull(state.errorMessage)
        assertFalse(state.hasError)
    }

    @Test
    fun `OnProductClicked contains product id`(){
        //Given
        val productId = "product-001"
        //When
        val action = ProductListAction.OnProductClicked(productId)
        //Then
        assertEquals(productId, action.productId)
    }

    @Test
    fun `searchProducts contains search query`(){
        //Given
        val query = "laptop"

        //When
        val action = ProductListAction.SearchProducts(query)

        //Then
        assertEquals(query, action.query)
    }

    @Test
    fun `onScrollNearEnd contains scroll information`(){
        //Given
        val lastVisibleItemIndex = 0
        val totalItemsCount = 10
        //When
        val action = ProductListAction.onScrollNearEnd(
            lastVisibleItemIndex = lastVisibleItemIndex,
            totalItemsCount = totalItemsCount
        )
        //Then
        assertEquals(lastVisibleItemIndex, action.lastVisibleItemIndex)
        assertEquals(totalItemsCount, action.totalItemsCount)
    }
}