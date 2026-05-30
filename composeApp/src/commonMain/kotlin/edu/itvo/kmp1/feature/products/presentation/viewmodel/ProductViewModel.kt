package edu.itvo.kmp1.feature.products.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.itvo.kmp1.feature.products.domain.model.Product
import edu.itvo.kmp1.feature.products.domain.usecase.DeleteProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.ObserveProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.SaveProductUseCase
import edu.itvo.kmp1.feature.products.presentation.event.ProductEvent
import edu.itvo.kmp1.feature.products.presentation.state.ProductUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductViewModel(
    private val observeProductUseCase: ObserveProductUseCase,
    private val saveProductUseCase: SaveProductUseCase,
    private val deleteProductUseCase: DeleteProductUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        onEvent(ProductEvent.LoadProducts)
    }

    fun onEvent(event: ProductEvent) {
        when (event) {
            is ProductEvent.LoadProducts -> loadProducts()
            is ProductEvent.SaveProduct -> saveProduct(event.product)
            is ProductEvent.DeleteProduct -> deleteProduct(event.code)
        }
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val list = observeProductUseCase()
                _uiState.update { it.copy(isLoading = false, products = list) }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
            }
        }
    }

    private fun saveProduct(product: Product) {
        viewModelScope.launch {
            try {
                saveProductUseCase(product)
                loadProducts()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error al guardar el producto") }
            }
        }
    }

    private fun deleteProduct(code: String) {
        viewModelScope.launch {
            try {
                deleteProductUseCase(code)
                loadProducts()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Error al eliminar el producto") }
            }
        }
    }
}