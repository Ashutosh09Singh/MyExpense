package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.ProductProducerEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ProductProducerRepository
import com.ashutosh.myexpense.data.repository.ProductProducerRepositorySource
import com.ashutosh.myexpense.data.repository.ProductRepositorySource
import com.ashutosh.myexpense.data.repository.ProductVariantRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteProductProducerEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAllProductProducerEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetItemsForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetProductProducerEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByDayForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByMonthForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByWeekForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByYearForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentForProductProducerUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertProductProducerEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.MergeProductProducerEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateProductProducerEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ProductProducerModule {

    @Provides
    @Singleton
    fun provideProductProducerEntityDao(appDatabase: AppDatabase): ProductProducerEntityDao {
        return appDatabase.getProductProducerEntityDao()
    }

    @Provides
    @Singleton
    fun provideProductProducerRepository(
        dao: ProductProducerEntityDao
    ): ProductProducerRepositorySource {
        return ProductProducerRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertProductProducerEntityUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): InsertProductProducerEntityUseCase {
        return InsertProductProducerEntityUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideUpdateProductProducerEntityUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): UpdateProductProducerEntityUseCase {
        return UpdateProductProducerEntityUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideMergeProductProducerEntityUseCase(
        productRepository: ProductRepositorySource,
        productProducerRepository: ProductProducerRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): MergeProductProducerEntityUseCase {
        return MergeProductProducerEntityUseCase(
            productRepository,
            productProducerRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideDeleteProductProducerEntityUseCase(
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
        productProducerRepository: ProductProducerRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteProductProducerEntityUseCase {
        return DeleteProductProducerEntityUseCase(
            productRepository,
            productVariantRepository,
            itemRepository,
            productProducerRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideGetProductProducerEntityUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetProductProducerEntityUseCase {
        return GetProductProducerEntityUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllProductProducerEntityUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetAllProductProducerEntityUseCase {
        return GetAllProductProducerEntityUseCase(productProducerRepository)
    }

    /** DOMAIN */
    @Provides
    @Singleton
    fun provideGetTotalSpentForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetTotalSpentForProductProducerUseCase {
        return GetTotalSpentForProductProducerUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideGetItemsForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetItemsForProductProducerUseCase {
        return GetItemsForProductProducerUseCase(productProducerRepository)
    }

    /** DOMAIN CHART */
    @Provides
    @Singleton
    fun provideGetTotalSpentByDayForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetTotalSpentByDayForProductProducerUseCase {
        return GetTotalSpentByDayForProductProducerUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByWeekForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetTotalSpentByWeekForProductProducerUseCase {
        return GetTotalSpentByWeekForProductProducerUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByMonthForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetTotalSpentByMonthForProductProducerUseCase {
        return GetTotalSpentByMonthForProductProducerUseCase(productProducerRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByYearForProductProducerUseCase(
        productProducerRepository: ProductProducerRepositorySource
    ): GetTotalSpentByYearForProductProducerUseCase {
        return GetTotalSpentByYearForProductProducerUseCase(productProducerRepository)
    }
}
