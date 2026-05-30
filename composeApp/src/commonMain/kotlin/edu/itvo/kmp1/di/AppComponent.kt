package edu.itvo.kmp1.di

import edu.itvo.kmp1.core.network.createHttpClient
import edu.itvo.kmp1.feature.customer.data.datasource.remote.CustomerRemoteDataSource
import edu.itvo.kmp1.feature.customer.data.remote.CustomerApi
import edu.itvo.kmp1.feature.customer.data.repository.CustomerRepositoryImpl
import edu.itvo.kmp1.feature.customer.domain.usecase.DeleteCustomerUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.ObserveCustomersUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.SaveCustomerUseCase
import edu.itvo.kmp1.feature.customer.presentation.viewmodel.CustomerViewModel

import edu.itvo.kmp1.feature.products.data.datasource.remote.ProductRemoteDataSourceImpl
import edu.itvo.kmp1.feature.products.data.remote.ProductApi
import edu.itvo.kmp1.feature.products.data.repository.ProductRepositoryImpl
import edu.itvo.kmp1.feature.products.domain.usecase.DeleteProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.ObserveProductUseCase
import edu.itvo.kmp1.feature.products.domain.usecase.SaveProductUseCase
import edu.itvo.kmp1.feature.products.presentation.viewmodel.ProductViewModel

class AppComponent {


    private val httpClient = createHttpClient()


    private val api = CustomerApi(
        client = httpClient,
        baseUrl = "http://192.168.0.23:3005"
        //baseUrl = "http://localhost:3005"
    )

    private val remote = CustomerRemoteDataSource(api)

    private val repository = CustomerRepositoryImpl(remote)

    private val observeCustomersUseCase = ObserveCustomersUseCase(repository)

    private val saveCustomerUseCase = SaveCustomerUseCase(repository)

    private val deleteCustomerUseCase = DeleteCustomerUseCase(repository)

    val customerViewModel = CustomerViewModel(
        observeCustomersUseCase,
        saveCustomerUseCase,
        deleteCustomerUseCase
    )

    private val productApi = ProductApi(
        client = httpClient,
           baseUrl = "http://192.168.0.23:3005"
            //baseUrl = "http://localhost:3005"
    )

    private val productRemote = ProductRemoteDataSourceImpl(productApi)

    private val productRepository = ProductRepositoryImpl(productRemote)

    private val observeProductUseCase = ObserveProductUseCase(productRepository)

    private val saveProductUseCase = SaveProductUseCase(productRepository)

    private val deleteProductUseCase = DeleteProductUseCase(productRepository)

    val productViewModel = ProductViewModel(
        observeProductUseCase,
        saveProductUseCase,
        deleteProductUseCase
    )
}