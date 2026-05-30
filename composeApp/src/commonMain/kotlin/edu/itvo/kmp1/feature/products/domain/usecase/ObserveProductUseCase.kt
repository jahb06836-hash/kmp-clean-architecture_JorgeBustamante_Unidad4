package edu.itvo.kmp1.feature.products.domain.usecase


import edu.itvo.kmp1.feature.products.domain.model.Product
import edu.itvo.kmp1.feature.products.domain.repository.ProductRepository

class ObserveProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(): List<Product> = repository.getProducts()
}