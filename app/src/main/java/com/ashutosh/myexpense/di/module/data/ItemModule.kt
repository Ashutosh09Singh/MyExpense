package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.ItemEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepository
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ProductRepositorySource
import com.ashutosh.myexpense.data.repository.ProductVariantRepositorySource
import com.ashutosh.myexpense.data.repository.TransactionRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteItemEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetItemEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetNewestItemEntityByProductUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetNewestItemEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertItemEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateItemEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ItemModule {

    @Provides
    @Singleton
    fun provideItemEntityDao(appDatabase: AppDatabase): ItemEntityDao {
        return appDatabase.getItemEntityDao()
    }

    @Provides
    @Singleton
    fun provideItemRepository(dao: ItemEntityDao): ItemRepositorySource {
        return ItemRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertItemEntityUseCase(
        transactionRepository: TransactionRepositorySource,
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
    ): InsertItemEntityUseCase {
        return InsertItemEntityUseCase(
            transactionRepository,
            productRepository,
            productVariantRepository,
            itemRepository,
        )
    }

    @Provides
    @Singleton
    fun provideUpdateItemEntityUseCase(
        transactionRepository: TransactionRepositorySource,
        productRepository: ProductRepositorySource,
        productVariantRepository: ProductVariantRepositorySource,
        itemRepository: ItemRepositorySource,
    ): UpdateItemEntityUseCase {
        return UpdateItemEntityUseCase(
            transactionRepository,
            productRepository,
            productVariantRepository,
            itemRepository,
        )
    }

    @Provides
    @Singleton
    fun provideDeleteItemEntityUseCase(
        itemRepository: ItemRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteItemEntityUseCase {
        return DeleteItemEntityUseCase(itemRepository, performAutomaticBackupIfEnabledUseCase)
    }

    @Provides
    @Singleton
    fun provideGetItemEntityUseCase(itemRepository: ItemRepositorySource): GetItemEntityUseCase {
        return GetItemEntityUseCase(itemRepository)
    }

    @Provides
    @Singleton
    fun provideGetNewestItemEntityUseCase(
        itemRepository: ItemRepositorySource
    ): GetNewestItemEntityUseCase {
        return GetNewestItemEntityUseCase(itemRepository)
    }

    @Provides
    @Singleton
    fun provideGetNewestItemEntityByProductUseCase(
        itemRepository: ItemRepositorySource
    ): GetNewestItemEntityByProductUseCase {
        return GetNewestItemEntityByProductUseCase(itemRepository)
    }

    /** DOMAIN */
}
