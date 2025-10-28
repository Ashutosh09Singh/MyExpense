package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.ProductVariantEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ProductRepositorySource
import com.ashutosh.myexpense.data.repository.ProductVariantRepository
import com.ashutosh.myexpense.data.repository.ProductVariantRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteProductVariantEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAllGlobalProductVariantEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetProductVariantEntityByProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetProductVariantEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductVariantEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.MergeProductVariantEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateProductVariantEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ProductVariantModule {

    @Provides
    @Singleton
    fun provideProductVariantEntityDao(appDatabase: AppDatabase): ProductVariantEntityDao {
        return appDatabase.getProductVariantEntityDao()
    }

    @Provides
    @Singleton
    fun provideProductVariantRepository(
        dao: ProductVariantEntityDao
    ): ProductVariantRepositorySource {
        return ProductVariantRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertProductVariantEntityUseCase(
        itemRepository: ItemRepositorySource,
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
    ): InsertProductVariantEntityUseCase {
        return InsertProductVariantEntityUseCase(
            itemRepository,
            productRepository,
            productVariantRepository,
        )
    }

    @Provides
    @Singleton
    fun provideUpdateProductVariantEntityUseCase(
        itemRepository: ItemRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
    ): UpdateProductVariantEntityUseCase {
        return UpdateProductVariantEntityUseCase(itemRepository, productVariantRepository)
    }

    @Provides
    @Singleton
    fun provideMergeProductVariantEntityUseCase(
        itemRepository: ItemRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): MergeProductVariantEntityUseCase {
        return MergeProductVariantEntityUseCase(
            itemRepository,
            productVariantRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideDeleteProductVariantEntityUseCase(
        itemRepository: ItemRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteProductVariantEntityUseCase {
        return DeleteProductVariantEntityUseCase(
            itemRepository,
            productVariantRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideGetProductVariantEntityUseCase(
        productVariantRepository: ProductVariantRepositorySource
    ): GetProductVariantEntityUseCase {
        return GetProductVariantEntityUseCase(productVariantRepository)
    }

    @Provides
    @Singleton
    fun provideGetProductVariantEntityByProductUseCase(
        productVariantRepository: ProductVariantRepositorySource
    ): GetProductVariantEntityByProductUseCase {
        return GetProductVariantEntityByProductUseCase(productVariantRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllGlobalProductVariantEntityUseCase(
        productVariantRepository: ProductVariantRepositorySource
    ): GetAllGlobalProductVariantEntityUseCase {
        return GetAllGlobalProductVariantEntityUseCase(productVariantRepository)
    }

    /** DOMAIN */
}
