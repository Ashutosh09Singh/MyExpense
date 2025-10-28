package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.ProductCategoryEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ProductCategoryRepository
import com.ashutosh.myexpense.data.repository.ProductCategoryRepositorySource
import com.ashutosh.myexpense.data.repository.ProductRepositorySource
import com.ashutosh.myexpense.data.repository.ProductVariantRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAllProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetItemsForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByDayForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByMonthForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByProductCategoryByMonthUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByWeekForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByYearForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentForProductCategoryUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.MergeProductCategoryEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateProductCategoryEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ProductCategoryModule {

    @Provides
    @Singleton
    fun provideProductCategoryEntityDao(appDatabase: AppDatabase): ProductCategoryEntityDao {
        return appDatabase.getProductCategoryEntityDao()
    }

    @Provides
    @Singleton
    fun provideProductCategoryRepository(
        dao: ProductCategoryEntityDao
    ): ProductCategoryRepositorySource {
        return ProductCategoryRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertProductCategoryEntityUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): InsertProductCategoryEntityUseCase {
        return InsertProductCategoryEntityUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideUpdateProductCategoryEntityUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): UpdateProductCategoryEntityUseCase {
        return UpdateProductCategoryEntityUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideMergeProductCategoryEntityUseCase(
        productRepository: ProductRepositorySource,
        productCategoryRepository: ProductCategoryRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): MergeProductCategoryEntityUseCase {
        return MergeProductCategoryEntityUseCase(
            productRepository,
            productCategoryRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideDeleteProductCategoryEntityUseCase(
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
        productCategoryRepository: ProductCategoryRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteProductCategoryEntityUseCase {
        return DeleteProductCategoryEntityUseCase(
            productRepository,
            productVariantRepository,
            itemRepository,
            productCategoryRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideGetProductCategoryEntityUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetProductCategoryEntityUseCase {
        return GetProductCategoryEntityUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllProductCategoryEntityUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetAllProductCategoryEntityUseCase {
        return GetAllProductCategoryEntityUseCase(productCategoryRepository)
    }

    /** DOMAIN */
    @Provides
    @Singleton
    fun provideGetTotalSpentForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentForProductCategoryUseCase {
        return GetTotalSpentForProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetItemsForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetItemsForProductCategoryUseCase {
        return GetItemsForProductCategoryUseCase(productCategoryRepository)
    }

    /** DOMAIN CHART */
    @Provides
    @Singleton
    fun provideGetTotalSpentByDayForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByDayForProductCategoryUseCase {
        return GetTotalSpentByDayForProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByWeekForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByWeekForProductCategoryUseCase {
        return GetTotalSpentByWeekForProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByMonthForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByMonthForProductCategoryUseCase {
        return GetTotalSpentByMonthForProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByYearForProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByYearForProductCategoryUseCase {
        return GetTotalSpentByYearForProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByProductCategoryUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByProductCategoryUseCase {
        return GetTotalSpentByProductCategoryUseCase(productCategoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByProductCategoryByMonthUseCase(
        productCategoryRepository: ProductCategoryRepositorySource
    ): GetTotalSpentByProductCategoryByMonthUseCase {
        return GetTotalSpentByProductCategoryByMonthUseCase(productCategoryRepository)
    }
}
