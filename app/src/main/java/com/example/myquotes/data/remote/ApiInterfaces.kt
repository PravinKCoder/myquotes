package com.example.myquotes.data.remote

import com.example.myquotes.domain.models.AllQuoteDC
import com.example.myquotes.domain.models.Quote
import com.example.myquotes.network.ALL_QUOTE
import com.example.myquotes.network.GET_SINGLE_QUOTE
import com.example.myquotes.network.RANDOM_QUOTE
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterfaces {
    @GET(ALL_QUOTE)
    suspend fun getAllQuote(): Response<AllQuoteDC>

    @GET(RANDOM_QUOTE)
    suspend fun getRandomQuote(): Response<AllQuoteDC.Quote>

    @GET(GET_SINGLE_QUOTE)
    suspend fun getSingleQuote(@Path("id") id: String): Response<AllQuoteDC.Quote>
}