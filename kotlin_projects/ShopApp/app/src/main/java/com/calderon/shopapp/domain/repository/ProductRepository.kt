package com.calderon.shopapp.domain.repository

// domain/repository/ProductRepository.kt

import com.calderon.shopapp.data.remote.dto.PaginatedDto
import com.calderon.shopapp.data.remote.dto.ProductStatsDto
import com.calderon.shopapp.data.remote.dto.RestockResponseDto
import com.calderon.shopapp.domain.model.Product
import com.calderon.shopapp.domain.model.ProductFilters
import com.calderon.shopapp.domain.model.ProductPayload

interface ProductRepository {
    suspend fun getProducts(filters: ProductFilters): Result<Pair<List<Product>, Int>>
    suspend fun getProduct(id: Int): Result<Product>
    suspend fun createProduct(payload: ProductPayload): Result<Product>
    suspend fun updateProduct(id: Int, payload: ProductPayload): Result<Product>
    suspend fun deleteProduct(id: Int): Result<Unit>
    suspend fun restock(id: Int, quantity: Int): Result<Int>
    suspend fun getStats(): Result<Map<String, Any>>
}