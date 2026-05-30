package edu.itvo.kmp1.feature.products.data.repository


import edu.itvo.kmp1.feature.products.data.datasource.remote.ProductRemoteDataSource
import edu.itvo.kmp1.feature.products.data.mapper.toDomain
import edu.itvo.kmp1.feature.products.data.mapper.toDto
import edu.itvo.kmp1.feature.products.domain.model.Product
import edu.itvo.kmp1.feature.products.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val remoteDataSource: ProductRemoteDataSource
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {
        return remoteDataSource.getProducts().map { it.toDomain() }
    }

    override suspend fun saveProduct(product: Product) {
        remoteDataSource.saveProduct(product.toDto())
    }

    override suspend fun deleteProduct(code: String) {
        remoteDataSource.deleteProduct(code)
    }
}