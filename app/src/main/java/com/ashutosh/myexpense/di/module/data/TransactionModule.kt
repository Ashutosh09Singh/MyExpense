package com.ashutosh.myexpense.di.module.data

import com.ashutosh.myexpense.data.dao.TransactionEntityDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.ItemRepositorySource
import com.ashutosh.myexpense.data.repository.ShopRepositorySource
import com.ashutosh.myexpense.data.repository.TransactionRepository
import com.ashutosh.myexpense.data.repository.TransactionRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.DeleteTransactionEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetAllTransactionsUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetNewestTransactionEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByDayUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByMonthUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByWeekUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentByYearUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTotalSpentUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTransactionEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetTransactionUseCase
import com.ashutosh.myexpense.domain.usecase.data.InsertTransactionEntityUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.UpdateTransactionEntityUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class TransactionModule {

    @Provides
    @Singleton
    fun provideTransactionEntityDao(appDatabase: AppDatabase): TransactionEntityDao {
        return appDatabase.getTransactionEntityDao()
    }

    @Provides
    @Singleton
    fun provideTransactionRepository(dao: TransactionEntityDao): TransactionRepositorySource {
        return TransactionRepository(dao)
    }

    /** ENTITY */
    @Provides
    @Singleton
    fun provideInsertTransactionEntityUseCase(
        shopRepository: ShopRepositorySource,
        transactionRepository: TransactionRepositorySource,
    ): InsertTransactionEntityUseCase {
        return InsertTransactionEntityUseCase(shopRepository, transactionRepository)
    }

    @Provides
    @Singleton
    fun provideUpdateTransactionEntityUseCase(
        shopRepository: ShopRepositorySource,
        transactionRepository: TransactionRepositorySource,
    ): UpdateTransactionEntityUseCase {
        return UpdateTransactionEntityUseCase(shopRepository, transactionRepository)
    }

    @Provides
    @Singleton
    fun provideDeleteTransactionEntityUseCase(
        itemRepository: ItemRepositorySource,
        transactionRepository: TransactionRepositorySource,
        performAutomaticBackupIfEnabledUseCase: PerformAutomaticBackupIfEnabledUseCase,
    ): DeleteTransactionEntityUseCase {
        return DeleteTransactionEntityUseCase(
            itemRepository,
            transactionRepository,
            performAutomaticBackupIfEnabledUseCase,
        )
    }

    @Provides
    @Singleton
    fun provideGetTransactionEntityUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTransactionEntityUseCase {
        return GetTransactionEntityUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetNewestTransactionEntityUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetNewestTransactionEntityUseCase {
        return GetNewestTransactionEntityUseCase(transactionRepository)
    }

    /** DOMAIN */
    @Provides
    @Singleton
    fun provideGetTransactionUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTransactionUseCase {
        return GetTransactionUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllTransactionsUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetAllTransactionsUseCase {
        return GetAllTransactionsUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTotalSpentUseCase {
        return GetTotalSpentUseCase(transactionRepository)
    }

    /** DOMAIN CHART */
    @Provides
    @Singleton
    fun provideGetTotalSpentByDayUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTotalSpentByDayUseCase {
        return GetTotalSpentByDayUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByWeekUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTotalSpentByWeekUseCase {
        return GetTotalSpentByWeekUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByMonthUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTotalSpentByMonthUseCase {
        return GetTotalSpentByMonthUseCase(transactionRepository)
    }

    @Provides
    @Singleton
    fun provideGetTotalSpentByYearUseCase(
        transactionRepository: TransactionRepositorySource
    ): GetTotalSpentByYearUseCase {
        return GetTotalSpentByYearUseCase(transactionRepository)
    }
}
