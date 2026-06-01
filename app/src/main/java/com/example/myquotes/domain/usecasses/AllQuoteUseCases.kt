package com.example.myquotes.domain.usecasses

import com.example.myquotes.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AllQuoteUseCases @Inject constructor(
    private val repository: QuoteRepository
) {
    operator fun invoke() = flow {
        repository.getAllQuote().let {
            if (it.isSuccessful) {
                emit(it.body()?.quotes)
            }
        }
    }
}