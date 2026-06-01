package com.example.myquotes.domain.usecasses

import com.example.myquotes.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetSingleUseCase @Inject constructor(
    private val quoteRepository: QuoteRepository
) {
    operator fun invoke(id: String) = flow {
        quoteRepository.getSingleQuote(id).let {
            if (it.isSuccessful)
                emit(it.body())
        }

    }
}