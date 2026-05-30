package edu.itvo.kmp1.navigation

// Propósito: Define los destinos lógicos del módulo de productos para controlar la navegación estructurada en la interfaz.
sealed class ProductDestination {

    data object List : ProductDestination()

    data object Form : ProductDestination()
}