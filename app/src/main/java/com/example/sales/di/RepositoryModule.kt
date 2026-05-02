package com.example.sales.di

import com.example.sales.data.remote.datasource.CustomerRemoteDataSource
import com.example.sales.data.remote.datasource.CustomerRemoteDataSourceImpl
import com.example.sales.data.remote.datasource.ProductRemoteDataSource
import com.example.sales.data.remote.datasource.ProductRemoteDataSourceImpl
import com.example.sales.data.repository.ProductRepositoryImpl



import com.example.sales.data.repository.CustomerRepositoryImpl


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

    @Binds
    @Singleton
    abstract fun bindCustomerRemoteDataSource(
        customerRemoteDataSourceImpl: CustomerRemoteDataSourceImpl
    ): CustomerRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindCustomerRepository(
        customerRepositoryImpl: CustomerRepositoryImpl
    ): CustomerRepository

    @Binds
    @Singleton
    abstract fun bindProductRemoteDataSource(
        productRemoteDataSourceImpl: ProductRemoteDataSourceImpl
    ): ProductRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindProductRepository(
        productRepositoryImpl: ProductRepositoryImpl
    ): ProductRepository
}