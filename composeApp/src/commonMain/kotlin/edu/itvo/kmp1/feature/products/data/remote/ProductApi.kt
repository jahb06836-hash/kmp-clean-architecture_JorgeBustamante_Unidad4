package edu.itvo.kmp1.feature.products.data.remote

import edu.itvo.kmp1.feature.products.data.dto.ProductDto
import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType // 👈 IMPORT CRÍTICO PARA EL MANEJO DE FORMATOS
import io.ktor.http.contentType // 👈 IMPORT CRÍTICO PARA ASIGNAR EL FORMATO
import kotlinx.serialization.json.Json

private val jsonDecoder = Json {
    ignoreUnknownKeys = true
}

class ProductApi(
    private val client: HttpClient,
    private val baseUrl: String
) {
    suspend fun getProducts(): List<ProductDto> {
        val jsonString = client.get {
            url("$baseUrl/products")
        }.bodyAsText()

        val response = jsonDecoder.decodeFromString<ProductResponse>(jsonString)

        return response.data
    }

    suspend fun saveProduct(product: ProductDto) {
        client.post {
            url("$baseUrl/products")
            contentType(ContentType.Application.Json)
            setBody(product)
        }
    }

    suspend fun deleteProduct(code: String) {
        client.delete {
            url("$baseUrl/products/$code")
            contentType(ContentType.Application.Json)
        }
    }
}