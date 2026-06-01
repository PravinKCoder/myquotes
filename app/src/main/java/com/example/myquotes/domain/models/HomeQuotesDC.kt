package com.example.myquotes.domain.models

data class HomeQuotesDC(
    val randomQuote: AllQuoteDC.Quote? = null,
    val allQuoteList : List<AllQuoteDC.Quote>?=null
)
