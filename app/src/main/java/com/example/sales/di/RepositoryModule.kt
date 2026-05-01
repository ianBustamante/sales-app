package com.example.sales.di
import com.example.sales.data.local.repository.RoomCustomerRepository
import com.example.sales.data.remote.datasource.CustomerRemoteDataSource
import com.example.sales.data.remote.datasource.CustomerRemoteDataSourceImpl

import com.example.sales.data.remote.datasource.ProductRemoteDataSource
import com.example.sales.data.remote.datasource.ProductRemoteDataSourceImpl
import com.example.sales.data.respository.ProductRepositoryImpl
import com.example.sales.domain.repository.CustomerRepository
import com.example.sales.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    // --- LO QUE YA TENÍAS DE PRODUCTOS ---
    @Binds
    @Singleton
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository

    @Binds
    @Singleton
    abstract fun bindProductRemoteDataSource(
        productRemoteDataSourceImpl: ProductRemoteDataSourceImpl
    ): ProductRemoteDataSource


    // 🔥 --- LO NUEVO PARA LOS CLIENTES --- 🔥

    @Binds
    @Singleton
    abstract fun bindCustomerRepository(
        customerRepositoryImpl: RoomCustomerRepository // 👈 OJO: Pon aquí el nombre exacto de tu clase Implementation de clientes
    ): CustomerRepository

    @Binds
    @Singleton
    abstract fun bindCustomerRemoteDataSource(
        customerRemoteDataSourceImpl: CustomerRemoteDataSourceImpl
    ): CustomerRemoteDataSource
}