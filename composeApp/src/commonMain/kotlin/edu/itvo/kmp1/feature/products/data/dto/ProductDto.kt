package edu.itvo.kmp1.feature.products.data.dto

import kotlinx.serialization.Serializable


@Serializable
data class ProductDto(
    val code: String,
    val description: String,
    val category: String,
    val stock: Int,
    val price: Double,
    val taxable: Boolean
)