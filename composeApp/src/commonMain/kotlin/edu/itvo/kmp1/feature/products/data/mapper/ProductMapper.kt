package edu.itvo.kmp1.feature.products.data.mapper

import edu.itvo.kmp1.feature.products.data.dto.ProductDto
import edu.itvo.kmp1.feature.products.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        code = this.code,
        description = this.description,
        category = this.category,
        stock = this.stock,
        price = this.price,
        taxable = this.taxable
    )
}

fun Product.toDto(): ProductDto {
    return ProductDto(
        code = this.code,
        description = this.description,
        category = this.category,
        stock = this.stock,
        price = this.price,
        taxable = this.taxable
    )
}