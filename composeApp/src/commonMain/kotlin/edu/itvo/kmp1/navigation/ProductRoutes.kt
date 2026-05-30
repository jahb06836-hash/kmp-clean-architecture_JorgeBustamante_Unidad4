package edu.itvo.kmp1.navigation

// Propósito: Define las rutas de navegación exclusivas para el módulo de productos en plural de forma idéntica a clientes.
sealed class ProductRoutes(val route: String) {

    data object List : ProductRoutes("products/list")

    data object Form : ProductRoutes("products/form")
}