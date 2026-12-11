package com.aurora03.publicproductcodingchallengecompose.data.model

import com.squareup.moshi.Moshi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ApiErrorResponseDtoTest {
    private val moshi = Moshi.Builder()
        .build()

    private val adapter = moshi.adapter(ApiErrorResponseDto::class.java)

    @Test
    fun `deserialize error response with all fields`(){
        val json = """
            {
                "error": {
                    "code": "VALIDATION_ERROR",
                    "message": "Los datos enviados no son válidos.",
                    "fields": {
                        "limit": ["El límite debe ser mayor o igual a 1."]
                    }
                },
                "requestId": "request-001"
            }
        """.trimIndent()

        val result = adapter.fromJson(json)

        assertNotNull(result)
        assertEquals("request-001", result?.requestId)
        assertEquals("VALIDATION_ERROR", result?.error?.code)
        assertEquals(
            "Los datos enviados no son válidos.",
            result?.error?.message
        )
        assertEquals(
            listOf("El límite debe ser mayor o igual a 1."),
            result?.error?.fields?.get("limit")
        )
    }

    @Test
    fun `deserialize error response with multiple field errors`() {

        // GIVEN: respuesta JSON con varios campos y mensajes.
        val json = """
            {
                "error": {
                    "code": "VALIDATION_ERROR",
                    "message": "Error de validación.",
                    "fields": {
                        "limit": [
                            "Debe ser mayor o igual a 1.",
                            "Debe ser menor o igual a 100."
                        ],
                        "page": [
                            "Debe ser mayor o igual a 1."
                        ]
                    }
                },
                "requestId": "request-003"
            }
        """.trimIndent()

        // WHEN: convertimos el JSON en un DTO.
        val result = adapter.fromJson(json)

        // THEN: comprobamos que conserva todos los mensajes.
        assertNotNull(result)

        assertEquals(
            listOf(
                "Debe ser mayor o igual a 1.",
                "Debe ser menor o igual a 100."
            ),
            result?.error?.fields?.get("limit")
        )

        assertEquals(
            listOf("Debe ser mayor o igual a 1."),
            result?.error?.fields?.get("page")
        )
    }

    @Test
    fun `deserialize error response without fields`(){
        // GIVEN: respuesta JSON sin el campo opcional fields.
        val json = """
            {
                "error": {
                    "code": "NOT_FOUND",
                    "message": "Producto no encontrado."
                },
                "requestId": "request-002"
            }
        """.trimIndent()

        // WHEN: convertimos el JSON en un DTO.
        val result = adapter.fromJson(json)

        // THEN: comprobamos que fields tenga su valor predeterminado null.
        assertNotNull(result)
        assertEquals("request-002", result?.requestId)
        assertEquals("NOT_FOUND", result?.error?.code)
        assertEquals("Producto no encontrado.", result?.error?.message)
        assertNull(result?.error?.fields)
    }
}