package com.ashutosh.myexpense.di.module

import android.content.Context
import com.ashutosh.myexpense.data.dao.BackupDao
import com.ashutosh.myexpense.data.database.AppDatabase
import com.ashutosh.myexpense.data.repository.BackupRepository
import com.ashutosh.myexpense.data.repository.BackupRepositorySource
import com.ashutosh.myexpense.domain.usecase.data.CreateBackupUseCase
import com.ashutosh.myexpense.domain.usecase.data.DeleteBackupUseCase
import com.ashutosh.myexpense.domain.usecase.data.GetBackupsUseCase
import com.ashutosh.myexpense.domain.usecase.data.LoadBackupUseCase
import com.ashutosh.myexpense.domain.usecase.data.PerformAutomaticBackupIfEnabledUseCase
import com.ashutosh.myexpense.domain.usecase.data.ToggleBackupLockUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class BackupModule {
    @Provides
    @Singleton
    fun provideBackupDao(appDatabase: AppDatabase): BackupDao {
        return appDatabase.getBackupDao()
    }

    @Provides
    @Singleton
    fun provideBackupRepository(dao: BackupDao): BackupRepositorySource {
        return BackupRepository(dao)
    }

    @Provides
    @Singleton
    fun provideGetBackupsUseCase(@ApplicationContext context: Context): GetBackupsUseCase {
        return GetBackupsUseCase(context)
    }

    @Provides
    @Singleton
    fun provideCreateBackupUseCase(
        @ApplicationContext context: Context,
        backupRepositorySource: BackupRepositorySource,
    ): CreateBackupUseCase {
        return CreateBackupUseCase(context, backupRepositorySource)
    }

    @Provides
    @Singleton
    fun provideDeleteBackupUseCase(): DeleteBackupUseCase {
        return DeleteBackupUseCase()
    }

    @Provides
    @Singleton
    fun provideToggleBackupLockUseCase(): ToggleBackupLockUseCase {
        return ToggleBackupLockUseCase()
    }

    @Provides
    @Singleton
    fun provideLoadBackupUseCase(@ApplicationContext context: Context): LoadBackupUseCase {
        return LoadBackupUseCase(context)
    }

    @Provides
    @Singleton
    fun providePerformAutomaticBackupIfEnabledUseCaseUseCase(
        @ApplicationContext context: Context,
        getBackupsUseCase: GetBackupsUseCase,
        createBackupUseCase: CreateBackupUseCase,
        deleteBackupUseCase: DeleteBackupUseCase,
    ): PerformAutomaticBackupIfEnabledUseCase {
        return PerformAutomaticBackupIfEnabledUseCase(
            context,
            getBackupsUseCase,
            createBackupUseCase,
            deleteBackupUseCase,
        )
    }
}
