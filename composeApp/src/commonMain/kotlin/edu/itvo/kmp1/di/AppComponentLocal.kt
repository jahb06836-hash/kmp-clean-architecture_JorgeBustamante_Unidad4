package edu.itvo.kmp1.di

import edu.itvo.kmp1.feature.customer.data.repository.CustomerRepositoryLocalImpl
import edu.itvo.kmp1.feature.customer.domain.repository.CustomerRepository
import edu.itvo.kmp1.feature.customer.domain.usecase.DeleteCustomerUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.ObserveCustomersUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.SaveCustomerUseCase
import edu.itvo.kmp1.feature.customer.presentation.viewmodel.CustomerViewModel

// 🔹 IMPORTS DE PRODUCTOS LOCALES
import edu.itvo.kmp1.feature.products.data.repository.ProductRepositoryLocalImpl
import edu.itvo.kmp1.feature.products.domain.repository.ProductRepository
import edu.itvo.kmp1.feature.products.domain.usecase.DeleteProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.ObserveProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.SaveProductUseCase
import edu.itvo.kmp1.feature.products.presentation.viewmodel.ProductViewModel

class AppComponentLocal {


    private val repository: CustomerRepository by lazy {
        CustomerRepositoryLocalImpl()
    }

    private val observeCustomersUseCase by lazy {
        ObserveCustomersUseCase(repository)
    }

    private val saveCustomerUseCase by lazy {
        SaveCustomerUseCase(repository)
    }

    private val deleteCustomerUseCase by lazy {
        DeleteCustomerUseCase(repository)
    }

    val customerViewModel: CustomerViewModel by lazy {
        CustomerViewModel(
            observeCustomersUseCase,
            saveCustomerUseCase,
            deleteCustomerUseCase
        )
    }


    private val productRepository: ProductRepository by lazy {
        ProductRepositoryLocalImpl()
    }

    private val observeProductUseCase by lazy {
        ObserveProductUseCase(productRepository)
    }

    private val saveProductUseCase by lazy {
        SaveProductUseCase(productRepository)
    }

    private val deleteProductUseCase by lazy {
        DeleteProductUseCase(productRepository)
    }

    val productViewModel: ProductViewModel by lazy {
        ProductViewModel(
            observeProductUseCase,
            saveProductUseCase,
            deleteProductUseCase
        )
    }
}