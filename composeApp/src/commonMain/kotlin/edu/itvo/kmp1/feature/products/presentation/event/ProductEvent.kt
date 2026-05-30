package edu.itvo.kmp1.feature.products.presentation.event

import edu.itvo.kmp1.feature.products.domain.model.Product

sealed interface ProductEvent {
    object LoadProducts : ProductEvent

    data class SaveProduct(val product: Product) : ProductEvent

    data class DeleteProduct(val code: String) : ProductEvent
}