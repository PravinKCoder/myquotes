package com.example.myquotes.domain.usecasses

import com.example.myquotes.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RandomUseCases @Inject constructor(
    val quoteRepository: QuoteRepository
) {
    operator fun invoke() = flow {
        quoteRepository.getRandomQuote().let {
            if (it.isSuccessful) {
                emit(it.body())
            }
        }
    }
}