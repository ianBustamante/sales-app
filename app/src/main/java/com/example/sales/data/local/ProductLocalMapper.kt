package com.example.sales.data.remote.mapper

import com.example.sales.data.remote.dto.ProductDto
import com.example.sales.data.local.entity.ProductEntity
import com.example.sales.domain.model.Product

// Del JSON de Retrofit a Dominio
fun ProductDto.toDomain(): Product = Product(
    code = code,
    description = description,
    category = category,
    price = price,
    stock = stock,
    taxable = taxable
)

// Del JSON de Retrofit directo a Room
fun ProductDto.toEntity(): ProductEntity = ProductEntity(
    code = code,
    description = description,
    category = category,
    price = price,
    stock = stock,
    taxable = taxable
)

// De Dominio al JSON para enviar por POST
fun Product.toDto(): ProductDto = ProductDto(
    code = code,
    description = description,
    category = category,
    price = price,
    stock = stock,
    taxable = taxable
)