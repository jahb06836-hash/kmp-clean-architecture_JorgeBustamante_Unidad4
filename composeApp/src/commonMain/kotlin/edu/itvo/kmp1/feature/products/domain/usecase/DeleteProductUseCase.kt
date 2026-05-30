package edu.itvo.kmp1.feature.products.domain.usecase


import edu.itvo.kmp1.feature.products.domain.repository.ProductRepository

class DeleteProductUseCase(private val repository: ProductRepository) {
    suspend operator fun invoke(code: String) = repository.deleteProduct(code)
}