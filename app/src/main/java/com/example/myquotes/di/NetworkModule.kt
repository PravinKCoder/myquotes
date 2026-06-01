package com.example.myquotes.di

import com.example.myquotes.data.remote.ApiInterfaces
import com.example.myquotes.network.BASE_URLS
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    @Named("base_url")
    fun getBaseUrl(): String = BASE_URLS


    @Singleton
    @Provides
    fun getRetrofitClient(@Named("base_url") baseUrl: String): Retrofit =
        Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create())
            .build()

    @Singleton
    @Provides
    fun getApiClient(retrofit: Retrofit): ApiInterfaces {
        return retrofit.create(ApiInterfaces::class.java)
    }

}