package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.ProductEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ProductCategoryRepositorySource
import com.ashutosh.myexpense.data.repository.ProductProducerRepositorySource
import com.ashutosh.myexpense.data.repository.ProductRepository
import com.ashutosh.myexpense.data.repository.ProductRepositorySource
import com.ashutosh.myexpense.data.repository.ProductVariantRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteProductEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAllProductEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAveragePriceByShopByVariantByProducerByDayForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetItemsForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetProductEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByDayForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByMonthForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByWeekForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByYearForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentForProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.MergeProductEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateProductEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ProductModule {

    @Provides
    @Singleton
    fun provideProductEntityDao(appDatabase: AppDatabase): ProductEntityDao {
        return appDatabase.getProductEntityDao()
    }

    @Provides
    @Singleton
    fun provideProductRepository(dao: ProductEntityDao): ProductRepositorySource {
        return ProductRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertProductEntityUseCase(
        productRepository: ProductRepositorySource,
        productProducerRepository: ProductProducerRepositorySource,
        productCategoryRepository: ProductCategoryRepositorySource,
    ): InsertProductEntityUseCase {
        return InsertProductEntityUseCase(
            productRepository,
            productProducerRepository,
            productCategoryRepository,
        )
    }

    @Provides
    @Singleton
    fun provideUpdateProductEntityUseCase(
        productRepository: ProductRepositorySource,
        productProducerRepository: ProductProducerRepositorySource,
        productCategoryRepository: ProductCategoryRepositorySource,
    ): UpdateProductEntityUseCase {
        return UpdateProductEntityUseCase(
            productRepository,
            productProducerRepository,
            productCategoryRepository,
        )
    }

    @Provides
    @Singleton
    fun provideMergeProductEntityUseCase(
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): MergeProductEntityUseCase {
        return MergeProductEntityUseCase(
            productRepository,
            productVariantRepository,
            itemRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideDeleteProductEntityUseCase(
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteProductEntityUseCase {
        return DeleteProductEntityUseCase(
            productRepository,
            productVariantRepository,
            itemRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideGetProductEntityUseCase(
        productRepository: ProductRepositorySource
    ): GetProductEntityUseCase {
        return GetProductEntityUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllProductEntityUseCase(
        productRepository: ProductRepositorySource
    ): GetAllProductEntityUseCase {
        return GetAllProductEntityUseCase(productRepository)
    }

    /** DOMAIN */
    @Provides
    @Singleton
    fun provideGetTotalSpentForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetTotalSpentForProductUseCase {
        return GetTotalSpentForProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetItemsForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetItemsForProductUseCase {
        return GetItemsForProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByDayForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetTotalSpentByDayForProductUseCase {
        return GetTotalSpentByDayForProductUseCase(productRepository)
    }

    /** DOMAIN CHART */
    @Provides
    @Singleton
    fun provideGetTotalSpentByWeekForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetTotalSpentByWeekForProductUseCase {
        return GetTotalSpentByWeekForProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByMonthForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetTotalSpentByMonthForProductUseCase {
        return GetTotalSpentByMonthForProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByYearForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetTotalSpentByYearForProductUseCase {
        return GetTotalSpentByYearForProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetAveragePriceByShopByVariantByProducerByDayForProductUseCase(
        productRepository: ProductRepositorySource
    ): GetAveragePriceByShopByVariantByProducerByDayForProductUseCase {
        return GetAveragePriceByShopByVariantByProducerByDayForProductUseCase(productRepository)
    }
}
