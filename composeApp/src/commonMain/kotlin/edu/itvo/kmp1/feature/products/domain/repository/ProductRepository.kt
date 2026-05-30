package edu.itvo.kmp1.feature.products.domain.repository


import edu.itvo.kmp1.feature.products.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun saveProduct(product: Product)
    suspend fun deleteProduct(code: String)
}