package com.aurora03.publicproductcodingchallengecompose.data.model

import com.squareup.moshi.Moshi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ProductResponseDTOTest {

    private val moshi  = Moshi.Builder()
        .build()

    @Test
    fun `deserialize product JSON correctly`(){
        //Given
        val json = """
            {
                "id": "product-001",
                "spaceId": "space-001",
                "ownerId": null,
                "name": "Soporte ajustable para laptop",
                "description": "Soporte ergonomico",
                "price": 34900,
                "currency": "MXN",
                "stock": 10,
                "status": "ACTIVE",
                "categoryId": "category-001",
                "images": [],
                "version": 1,
                "createdAt": "2026-12-10T10:00:00Z",
                "updatedAt": "2026-12-10T10:00:00Z",
                "category": {
                    "id": "category-001",
                    "name": "Accesorios",
                    "slug": "accesorios"
                }
            }
            
        """.trimIndent()

        //When
        val adapter = moshi.adapter(ProductDto::class.java)
        val product = adapter.fromJson(json)

        //Then
        assertNotNull(product)
        assertEquals("product-001", product?.id)
        assertEquals("Soporte ajustable para laptop", product?.name)
        assertEquals(34900, product?.price)
        assertEquals("MXN", product?.currency)
        assertEquals(10, product?.stock)
        assertEquals(null, product?.ownerId)
        assertEquals("Accesorios", product?.category?.name)
        assertEquals("accesorios", product?.category?.slug)

    }

    @Test
    fun `deserialize product response correctly`() {

        // GIVEN
        val json = """
        {
            "data": [
                {
                    "id": "product-001",
                    "spaceId": "space-001",
                    "ownerId": null,
                    "name": "Soporte para laptop",
                    "description": "Soporte ergonomico",
                    "price": 34900,
                    "currency": "MXN",
                    "stock": 10,
                    "status": "ACTIVE",
                    "categoryId": "category-001",
                    "images": [],
                    "version": 1,
                    "createdAt": "2026-12-10T10:00:00Z",
                    "updatedAt": "2026-12-10T10:00:00Z",
                    "category": {
                        "id": "category-001",
                        "name": "Accesorios",
                        "slug": "accesorios"
                    }
                },
                {
                    "id": "product-002",
                    "spaceId": "space-001",
                    "ownerId": null,
                    "name": "Teclado mecanico",
                    "description": "Teclado para computadora",
                    "price": 85000,
                    "currency": "MXN",
                    "stock": 5,
                    "status": "ACTIVE",
                    "categoryId": "category-001",
                    "images": [],
                    "version": 1,
                    "createdAt": "2026-12-10T10:00:00Z",
                    "updatedAt": "2026-12-10T10:00:00Z",
                    "category": {
                        "id": "category-001",
                        "name": "Accesorios",
                        "slug": "accesorios"
                    }
                }
            ],
            "meta": {
                "page": 1,
                "limit": 10,
                "total": 2,
                "totalPages": 1
            }
        }
    """.trimIndent()

        // WHEN
        // Obtenemos el adaptador que convierte el JSON
        // en un objeto ProductResponseDTO.
        val adapter = moshi.adapter(ProductResponseDTO::class.java)

        // Ejecutamos la deserialización.
        val response = adapter.fromJson(json)

        // THEN

        // Comprobamos que la respuesta se haya convertido.
        assertNotNull(response)

        // Comprobamos que la lista tenga dos productos.
        assertEquals(2, response?.data?.size)

        // Comprobamos que el primer producto tenga los datos esperados.
        assertEquals("product-001", response?.data?.get(0)?.id)
        assertEquals("Soporte para laptop", response?.data?.get(0)?.name)

        // Comprobamos que el segundo producto también se haya convertido.
        assertEquals("product-002", response?.data?.get(1)?.id)
        assertEquals("Teclado mecanico", response?.data?.get(1)?.name)

        // Comprobamos los datos de paginación.
        assertEquals(1, response?.meta?.page)
        assertEquals(10, response?.meta?.limit)
        assertEquals(2, response?.meta?.total)
        assertEquals(1, response?.meta?.totalPages)
    }
}