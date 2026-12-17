// di/RepositoryModule.kt
package com.calderon.shopapp.di

import com.calderon.shopapp.data.repository.AuthRepositoryImpl
import com.calderon.shopapp.data.repository.CategoryRepositoryImpl
import com.calderon.shopapp.data.repository.ProductRepositoryImpl
import com.calderon.shopapp.domain.repository.AuthRepository
import com.calderon.shopapp.domain.repository.CategoryRepository
import com.calderon.shopapp.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository

    @Binds @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    // Los demás repositorios se añaden en los módulos siguientes
}
