package edu.itvo.kmp1.feature.products.data.repository

import edu.itvo.kmp1.feature.customer.core.repository.BaseInMemoryRepository
import edu.itvo.kmp1.feature.products.domain.model.Product
import edu.itvo.kmp1.feature.products.domain.repository.ProductRepository
import kotlinx.coroutines.flow.first


class ProductRepositoryLocalImpl :
    BaseInMemoryRepository<Product, String>(),
    ProductRepository {

    override fun getId(item: Product): String = item.code


    override suspend fun getProducts(): List<Product> {
        return observeAll().first()
    }


    override suspend fun saveProduct(product: Product) {
        save(product)
    }


    override suspend fun deleteProduct(code: String) {
        deleteById(code)
    }
}