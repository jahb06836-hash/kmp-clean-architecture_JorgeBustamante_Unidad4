package edu.itvo.kmp1.feature.products.presentation.state

import edu.itvo.kmp1.feature.products.domain.model.Product

data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val errorMessage: String? = null
)