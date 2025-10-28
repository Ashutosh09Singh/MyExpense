package com.ashutosh.myexpense.di.module

import android.content.Context
import com.ashutosh.myexpense.data.repository.ImportRepositorySource
import com.ashutosh.myexpense.domain.usecase.ImportDataUIBlockingUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ImportDataUseCaseModule {
    @Provides
    @Singleton
    fun provideImportDataUIBlockingUseCase(
        @ApplicationContext context: Context,
        importRepository: ImportRepositorySource,
    ): ImportDataUIBlockingUseCase {
        return ImportDataUIBlockingUseCase(context, importRepository)
    }
}
