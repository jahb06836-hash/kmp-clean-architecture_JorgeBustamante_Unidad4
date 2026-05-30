package edu.itvo.kmp1.feature.products.domain.model

data class Product(
    val code: String,
    val description: String,
    val category: String,
    val stock: Int,
    val price: Double,
    val taxable: Boolean
)