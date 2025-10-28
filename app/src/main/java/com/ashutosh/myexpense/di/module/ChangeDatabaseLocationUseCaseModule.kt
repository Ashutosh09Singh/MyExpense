package com.ashutosh.myexpense.di.module

import android.content.Context
import com.ashutosh.myexpense.domain.usecase.ChangeDatabaseLocationUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class ChangeDatabaseLocationUseCaseModule {
    @Provides
    @Singleton
    fun provideChangeDatabaseLocationUseCase(
        @ApplicationContext context: Context
    ): ChangeDatabaseLocationUseCase {
        return ChangeDatabaseLocationUseCase(context)
    }
}
