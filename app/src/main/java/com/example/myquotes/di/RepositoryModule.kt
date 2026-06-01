package com.example.myquotes.di

import com.example.myquotes.data.remote.ApiInterfaces
import com.example.myquotes.data.repositoryimpl.QuoteRepositoryImpl
import com.example.myquotes.domain.repository.QuoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Singleton
    @Provides
    fun getQuotesRepository(
        apiInterfaces: ApiInterfaces
    ): QuoteRepository {
        return QuoteRepositoryImpl(apiInterfaces)
    }
}