package com.aurora03.publicproductcodingchallengecompose.core.di

import com.aurora03.publicproductcodingchallengecompose.data.repository.AppRepositoryImpl
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent:: class)
abstract class RepositoryModule{
    @Binds
    @Singleton
    abstract fun bindAppRepository(
        appRepositoryImpl: AppRepositoryImpl
    ): AppRepository
}
