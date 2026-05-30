package edu.itvo.kmp1.feature.products.data.remote

import kotlinx.serialization.Serializable
import edu.itvo.kmp1.feature.products.data.dto.ProductDto

@Serializable
data class ProductResponse(
    val success: Boolean,
    val data: List<ProductDto>
)