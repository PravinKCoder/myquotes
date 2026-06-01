package com.example.myquotes.domain.repository

import com.example.myquotes.domain.models.AllQuoteDC
import retrofit2.Response

interface QuoteRepository {
    suspend fun getAllQuote(): Response<AllQuoteDC>
    suspend fun getRandomQuote(): Response<AllQuoteDC.Quote>
    suspend fun getSingleQuote(id: String): Response<AllQuoteDC.Quote>
}