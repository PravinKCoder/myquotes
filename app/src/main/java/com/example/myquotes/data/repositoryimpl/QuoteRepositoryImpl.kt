package com.example.myquotes.data.repositoryimpl

import com.example.myquotes.data.remote.ApiInterfaces
import com.example.myquotes.domain.models.AllQuoteDC
import com.example.myquotes.domain.repository.QuoteRepository
import retrofit2.Response
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    val apiInterfaces: ApiInterfaces
) : QuoteRepository {
    override suspend fun getAllQuote(): Response<AllQuoteDC> {
        return apiInterfaces.getAllQuote()
    }

    override suspend fun getRandomQuote(): Response<AllQuoteDC.Quote> {
        return apiInterfaces.getRandomQuote()
    }

    override suspend fun getSingleQuote(id: String): Response<AllQuoteDC.Quote> {
        return apiInterfaces.getSingleQuote(id)
    }
}