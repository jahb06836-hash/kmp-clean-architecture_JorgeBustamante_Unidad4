package edu.itvo.kmp1.feature.products.data.datasource.remote


import edu.itvo.kmp1.feature.products.data.dto.ProductDto
import edu.itvo.kmp1.feature.products.data.remote.ProductApi

interface ProductRemoteDataSource {
    suspend fun getProducts(): List<ProductDto>
    suspend fun saveProduct(product: ProductDto)
    suspend fun deleteProduct(code: String)
}

class ProductRemoteDataSourceImpl(
    private val api: ProductApi
) : ProductRemoteDataSource {
    override suspend fun getProducts(): List<ProductDto> = api.getProducts()
    override suspend fun saveProduct(product: ProductDto) = api.saveProduct(product)
    override suspend fun deleteProduct(code: String) = api.deleteProduct(code)
}